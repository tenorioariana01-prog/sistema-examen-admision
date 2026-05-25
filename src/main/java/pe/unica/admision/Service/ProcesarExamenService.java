package pe.unica.admision.Service;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import pe.unica.admision.Model.*;
import pe.unica.admision.Repository.*;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ProcesarExamenService {

    @Autowired
    private RespuestaRepository respuestaRepo;

    @Autowired
    private ClaveRepository claveRepo;

    @Autowired
    private ResultadoRepository resultadoRepo;

    @Autowired
    private PostulanteRepository postulanteRepo;

    @Autowired
    private VacanteRepository vacanteRepo;

    @Autowired
    private ProcesoRepository procesoRepo;

    /**
     * 1. IMPORTACIÓN DEL CSV: Guarda las respuestas mapeando correctamente las columnas.

     */

    @Transactional
    public void guardarRespuestas(MultipartFile file) {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8))) {
            String linea;
            boolean esPrimeraLinea = true;

            List<Respuesta> listaParaGuardar = new ArrayList<>();

            while ((linea = br.readLine()) != null) {
                if (esPrimeraLinea) {
                    esPrimeraLinea = false;
                    continue; // Salta la cabecera del CSV
                }

                String[] fila = linea.split(",", -1);

                // Limpiar comillas y espacios en blanco
                for (int k = 0; k < fila.length; k++) {
                    fila[k] = fila[k].replace("\"", "").trim();
                }

                // Validación mínima de estructura
                if (fila.length < 3 || fila[0].isBlank()) continue;

                Respuesta r = new Respuesta();
                r.setLitho(fila[0]);   // "027324"
                r.setTema(fila[1]);    // "M"
                r.setCodigo(fila[2]);  // "75246387"

                // Evaluamos las 100 preguntas
                for (int i = 1; i <= 100; i++) {

                    int indiceColumna = 2 + i;

                    if (indiceColumna < fila.length) {
                        String resp = fila[indiceColumna];
                        r.setRespuestaPorNumero(i, resp);
                    } else {
                        r.setRespuestaPorNumero(i, "");
                    }
                }

                listaParaGuardar.add(r);
            }

            // Guardado limpio en lote
            respuestaRepo.saveAll(listaParaGuardar);

        } catch (Exception e) {
            throw new RuntimeException("Error al procesar el archivo de respuestas: " + e.getMessage(), e);
        }
    }

    /**
     * 2. PROCESAMIENTO Y CALIFICACIÓN: Compara el "arreglo" de respuestas del alumno
     * contra las claves cargadas en el Map (M, N, O, X, Y, Z)
     */
    @Transactional
    public void procesarExamen() {
        // Traemos todas las respuestas subidas
        List<Respuesta> respuestasAlumnos = respuestaRepo.findAll();
        List<Clave> todasLasClaves = claveRepo.findAll();

        // Indexamos las claves en un MAP por su TEMA en mayúsculas y sin espacios invisibles
        Map<String, Clave> mapaClaves = todasLasClaves.stream()
                .collect(Collectors.toMap(
                        c -> c.getTema().trim().toUpperCase(),
                        c -> c,
                        (c1, c2) -> c1 // Evita excepciones en caso de claves duplicadas en la BD
                ));

        // Indexamos las vacantes por Carrera en un mapa para búsquedas O(1) instantáneas
        Map<String, Vacante> mapaVacantes = vacanteRepo.findAll().stream()
                .collect(Collectors.toMap(
                        v -> v.getCarrera().trim().toUpperCase(),
                        v -> v,
                        (v1, v2) -> v1
                ));
        System.out.println("Vacantes cargadas: " + mapaVacantes.keySet());

        // Ver qué temas de clave están cargados
        System.out.println("=== CLAVES CARGADAS ===");
        mapaClaves.forEach((tema, clave) ->
                System.out.println("  Tema: [" + tema + "] → preg_001=" + clave.getRespuestaPorNumero(1))
        );

        List<Resultado> listaResultados = new ArrayList<>();

        // Evaluamos alumno por alumno
        for (Respuesta r : respuestasAlumnos) {

            // Buscamos la fila de claves en el Map usando el tema del alumno ("M", "Y", etc.)
            String temaAlumno = (r.getTema() != null) ? r.getTema().trim().toUpperCase() : "";
            Clave claveCorrecta = mapaClaves.get(temaAlumno);

            //  Ver si cada alumno encuentra su clave
            System.out.println("\n--- Alumno: " + r.getCodigo() + " | Tema: [" + temaAlumno + "] | Clave encontrada: " + (claveCorrecta != null ? "SÍ" : "NO ❌"));

            //
            int correctas = 0;
            int incorrectas = 0;
            int enBlanco = 0;

            for (int i = 1; i <= 100; i++) {
                String respAlumno = r.getRespuestaPorNumero(i);
                String respCorrecta = (claveCorrecta != null) ? claveCorrecta.getRespuestaPorNumero(i) : null;

                if (i <= 5) {
                    System.out.printf("  P%03d → alumno=[%s]  clave=[%s]  resultado=%s%n",
                            i,
                            respAlumno != null ? respAlumno : "NULL",
                            respCorrecta != null ? respCorrecta : "NULL",
                            (respAlumno == null || respAlumno.isBlank() || respAlumno.trim().equals("-")) ? "BLANCO"
                                    : (respCorrecta != null && respAlumno.trim().equalsIgnoreCase(respCorrecta.trim())) ? "✓ CORRECTA"
                                    : "✗ INCORRECTA"
                    );
                }

                if (respAlumno == null || respAlumno.isBlank() || respAlumno.trim().equals("-")) {
                    enBlanco++;
                } else if (respCorrecta == null || respCorrecta.isBlank()) {
                    correctas++; // ← clave vacía = punto a favor, siempre correcta
                } else if (respAlumno.trim().equalsIgnoreCase(respCorrecta.trim())) {
                    correctas++;
                } else {
                    incorrectas++;
                }
            }
            // Resumen del alumno
            System.out.printf("  RESUMEN → C=%d  I=%d  B=%d  (suma=%d)%n", correctas, incorrectas, enBlanco, correctas+incorrectas+enBlanco);



            double puntosGanados = correctas * 20.0;
            double puntosPerdidos = incorrectas * 1.875;
            double puntajeTotal = puntosGanados - puntosPerdidos;

            Resultado resultado = new Resultado();
            resultado.setCodigo(r.getCodigo());
            resultado.setCorrectas(correctas);
            resultado.setIncorrectas(incorrectas);
            resultado.setEnBlanco(enBlanco);


            java.math.BigDecimal bd = new java.math.BigDecimal(Double.toString(puntajeTotal));
            bd = bd.setScale(2, java.math.RoundingMode.HALF_UP); // Redondeo comercial estándar
            resultado.setPuntajeTotal(bd.doubleValue());

            postulanteRepo.findByCodigo(r.getCodigo()).ifPresent(postulante -> {
                resultado.setPostulante(postulante);
                resultado.setFacultad(postulante.getFacultad());
                resultado.setCarrera(postulante.getCarrera());
            });

            listaResultados.add(resultado);

        }

        // 3. ORDENAMIENTO Y GESTIÓN DE PUESTOS (RANKING)
        // Ordenamos la lista de mayor a menor puntaje
        listaResultados.sort((r1, r2) -> Double.compare(r2.getPuntajeTotal(), r1.getPuntajeTotal()));

        // Agrupamos en memoria los resultados por carrera para controlar los empates localmente
        // Agrupa por carrera
        Map<String, List<Resultado>> resultadosPorCarrera = listaResultados.stream()
                .filter(res -> res.getCarrera() != null)
                .collect(Collectors.groupingBy(
                        res -> res.getCarrera().trim().toUpperCase(),
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                lista -> {
                                    lista.sort((a, b) -> Double.compare(b.getPuntajeTotal(), a.getPuntajeTotal()));
                                    return lista;
                                }
                        )
                ));
        // Asigna mérito general
        int meritoGeneral = 1;
        listaResultados.sort((a, b) -> Double.compare(b.getPuntajeTotal(), a.getPuntajeTotal()));
        for (Resultado r : listaResultados) {
            r.setMerito(meritoGeneral++);
        }

        // Asigna condición por carrera con mérito por carrera
        for (Map.Entry<String, List<Resultado>> entry : resultadosPorCarrera.entrySet()) {
            String carreraKey = entry.getKey();
            List<Resultado> lista = entry.getValue();
            Vacante vacante = mapaVacantes.get(carreraKey);

            System.out.println("Carrera: [" + carreraKey + "] → vacante encontrada: " + (vacante != null ? vacante.getNumVacantes() : "NO ❌"));

            int meritoCarrera = 1;
            for (Resultado r : lista) {
                double puntajeMinimo = 600.0;

                if (vacante != null && r.getPuntajeTotal() >= puntajeMinimo) {
                    // Detecta empate en el borde de vacantes
                    int numVacantes = vacante.getNumVacantes();
                    double puntajeBorde = lista.size() > numVacantes
                            ? lista.get(numVacantes - 1).getPuntajeTotal()
                            : -1;

                    long empatadosEnBorde = lista.stream()
                            .filter(res -> res.getPuntajeTotal() == puntajeBorde)
                            .count();

                    if (meritoCarrera <= numVacantes || (empatadosEnBorde > 1 && r.getPuntajeTotal() == puntajeBorde)) {
                        r.setCondicion("Ingresó");
                    } else {
                        r.setCondicion("No ingresó");
                    }
                } else {
                    r.setCondicion("No ingresó");
                }
                meritoCarrera++;
            }
        }
        // Los que no tienen carrera asignada
        listaResultados.stream()
                .filter(r -> r.getCarrera() == null || r.getCarrera().isBlank())
                .forEach(r -> r.setCondicion("No ingresó"));

        // 4. PERSISTENCIA MASIVA (BATCH): Limpieza e inserción veloz de datos
        resultadoRepo.deleteAll();
        resultadoRepo.flush(); // Vacía la tabla anterior en una sola instrucción SQL
        resultadoRepo.saveAll(listaResultados); // Inserta los miles de registros en microsegundos

        // Guardamos el log de auditoría del proceso ejecutado
        Proceso proceso = new Proceso();
        proceso.setFecha(java.time.LocalDateTime.now());
        proceso.setTotalPostulantes(listaResultados.size());
        procesoRepo.save(proceso);
    }

    public List<ResultadoDTO> listarResultados() {
        List<Resultado> resultadosBD = resultadoRepo.findAll();

        // Convertimos cada entidad Resultado a un objeto ResultadoDTO
        return resultadosBD.stream().map(r -> {
            ResultadoDTO dto = new ResultadoDTO();
            dto.setCodigo(r.getCodigo());
            dto.setCorrectas(r.getCorrectas());
            dto.setIncorrectas(r.getIncorrectas());
            dto.setEnBlanco(r.getEnBlanco());
            dto.setPuntajeTotal(r.getPuntajeTotal());
            dto.setMerito(r.getMerito());
            return dto;
        }).collect(Collectors.toList());
    }
}