package pe.unica.admision.Controller;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import pe.unica.admision.Model.Resultado;
import pe.unica.admision.Model.ResultadoDTO;
import pe.unica.admision.Repository.ResultadoRepository;
import pe.unica.admision.Service.PdfService;
import pe.unica.admision.Service.ProcesarExamenService;

import java.io.IOException;
import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private ProcesarExamenService procesarExamenService;

    @Autowired
    private ResultadoRepository resultadoRepo;

    @Autowired
    private PdfService pdfService;

    // =========================
    // INICIO
    // =========================
    @GetMapping("")
    public String inicio() {
        return "admin";
    }

    // =========================
    // PROCESAR EXAMEN
    // =========================
    @PostMapping("/procesar-examen")
    public String procesarExamen(
            @RequestParam("respuestasFile") MultipartFile respuestasFile,
            Model model
    ) {
        // 1. Guardar respuestas
        procesarExamenService.guardarRespuestas(respuestasFile);

        // 2. Procesar examen
        procesarExamenService.procesarExamen();

        // 3. Obtener resultados como DTO
        List<ResultadoDTO> resultados = procesarExamenService.listarResultados();

        int totalPostulantes = resultados.size();
        int maxCorrectas = resultados.stream()
                .mapToInt(ResultadoDTO::getCorrectas)
                .max()
                .orElse(0);

        double puntajeMaximo = resultados.stream()
                .mapToDouble(ResultadoDTO::getPuntajeTotal)
                .max()
                .orElse(0);

        double puntajePromedio = resultados.stream()
                .mapToDouble(ResultadoDTO::getPuntajeTotal)
                .average()
                .orElse(0);

        // 4. Enviar a vista
        model.addAttribute("resultados", resultados);
        model.addAttribute("totalPostulantes", totalPostulantes);
        model.addAttribute("maxCorrectas", maxCorrectas);
        model.addAttribute("puntajeMaximo", puntajeMaximo);
        model.addAttribute("puntajePromedio", puntajePromedio);

        return "Resultados";
    }

    // =========================
    // EXPORTAR PDF
    // =========================
    @GetMapping("/exportar-pdf")
    public void exportarPDF(HttpServletResponse response)
            throws IOException {

        response.setContentType("application/pdf");

        response.setHeader(
                "Content-Disposition",
                "attachment; filename=resultados.pdf"
        );

        List<Resultado> resultados = resultadoRepo.findAll();

        pdfService.exportar(response, resultados);
    }
}