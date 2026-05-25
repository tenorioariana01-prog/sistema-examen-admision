package pe.unica.admision.Controller;


import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import pe.unica.admision.Model.Vacante;
import pe.unica.admision.Service.VacanteService;


@Controller
@RequestMapping("/vacantes")
public class VacanteController {

    @Autowired
    private VacanteService vacanteService;

    // Listar todas las vacantes
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("vacantes", vacanteService.listarTodas());
        model.addAttribute("vacante", new Vacante()); // para el formulario vacío
        return "vacantes";
    }

    // Guardar nueva vacante
    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute Vacante vacante,
                          BindingResult result,
                          RedirectAttributes flash,
                          Model model) {
        if (result.hasErrors()) {
            model.addAttribute("vacantes", vacanteService.listarTodas());
            return "vacantes/lista";
        }
        vacanteService.guardar(vacante);
        flash.addFlashAttribute("exito", "Vacante guardada correctamente");
        return "redirect:/vacantes";
    }

    // Cargar datos al formulario para editar
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("vacante", vacanteService.buscarPorId(id));
        model.addAttribute("vacantes", vacanteService.listarTodas());
        return "vacantes/lista";
    }

    // Eliminar
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
        vacanteService.eliminar(id);
        flash.addFlashAttribute("exito", "Vacante eliminada");
        return "redirect:/vacantes";
    }
}
