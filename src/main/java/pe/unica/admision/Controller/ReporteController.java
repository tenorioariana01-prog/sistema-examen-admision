package pe.unica.admision.Controller;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import pe.unica.admision.Model.Resultado;
import pe.unica.admision.Repository.ProcesoRepository;
import pe.unica.admision.Repository.ResultadoRepository;
import pe.unica.admision.Service.PdfService;

import java.io.IOException;
import java.util.List;

@Controller
public class ReporteController {

    @Autowired
    private ResultadoRepository resultadoRepo;

    @Autowired
    private ProcesoRepository procesoRepo;

    @Autowired
    private PdfService pdfService;

    // Vista de reportes con historial de procesos
    @GetMapping("/reportes")
    public String verReportes(Model model) {
        model.addAttribute("procesos", procesoRepo.findAll());
        return "Reportes";
    }

    //Generar reportes
    @GetMapping("/admin/reportes/pdf")
    public void generarPdf(HttpServletResponse response) throws IOException {

        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition",
                "inline; filename=reporte_admision.pdf");

        List<Resultado> resultados = resultadoRepo.findAllConPostulante();

        pdfService.exportar(response, resultados);
    }
}
