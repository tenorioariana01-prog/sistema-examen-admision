package pe.unica.admision.Service;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

import jakarta.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Service;

import pe.unica.admision.Model.Resultado;

import java.io.IOException;
import java.util.List;

@Service
public class PdfService {

    public void exportar(
            HttpServletResponse response,
            List<Resultado> resultados
    ) throws IOException {

        try {

            Document document = new Document(PageSize.A4.rotate());

            PdfWriter.getInstance(
                    document,
                    response.getOutputStream()
            );

            document.open();

            // =========================
            // TITULO
            // =========================

            Font tituloFont = FontFactory.getFont(
                    FontFactory.HELVETICA_BOLD,
                    18
            );

            Paragraph titulo = new Paragraph(
                    "REPORTE DE RESULTADOS - EXAMEN DE ADMISION",
                    tituloFont
            );

            titulo.setAlignment(Element.ALIGN_CENTER);

            titulo.setSpacingAfter(20);

            document.add(titulo);

            // =========================
            // TABLA
            // =========================

            PdfPTable tabla = new PdfPTable(6);

            tabla.setWidthPercentage(100);

            tabla.setWidths(new float[]{
                    2f, 4f, 4f, 4f, 2f, 3f
            });

            // =========================
            // ENCABEZADOS
            // =========================

            agregarEncabezado(tabla, "Código");
            agregarEncabezado(tabla, "Nombre");
            agregarEncabezado(tabla, "Apellido");
            agregarEncabezado(tabla, "Carrera");
            agregarEncabezado(tabla, "Calificación");
            agregarEncabezado(tabla, "Condición");

            // =========================
            // DATOS
            // =========================

            for (Resultado r : resultados) {

                tabla.addCell(
                        r.getCodigo() != null
                                ? r.getCodigo()
                                : "-"
                );

                tabla.addCell(
                        r.getPostulante() != null
                                ? r.getPostulante().getNombre()
                                : "-"
                );

                tabla.addCell(
                        r.getPostulante() != null
                                ? r.getPostulante().getApellido()
                                : "-"
                );

                tabla.addCell(
                        r.getPostulante() != null
                                ? r.getPostulante().getFacultad()
                                : "-"
                );

                tabla.addCell(
                        String.format("%.2f",
                                r.getPuntajeTotal())
                );

                tabla.addCell(
                        r.getCondicion() != null
                                ? r.getCondicion()
                                : "-"
                );
            }

            document.add(tabla);

            document.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // METODO ENCABEZADO
    // =========================

    private void agregarEncabezado(
            PdfPTable tabla,
            String texto
    ) {

        Font font = FontFactory.getFont(
                FontFactory.HELVETICA_BOLD
        );

        PdfPCell celda = new PdfPCell(
                new Phrase(texto, font)
        );

        celda.setHorizontalAlignment(
                Element.ALIGN_CENTER
        );

        celda.setPadding(8);

        tabla.addCell(celda);
    }
}