package pe.unica.admision.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.unica.admision.Model.Vacante;
import pe.unica.admision.Repository.VacanteRepository;

import java.util.List;

@Service
public class VacanteService {

    @Autowired
    private VacanteRepository vacanteRepo;

    public List<Vacante> listarTodas() {
        return vacanteRepo.findAll();
    }

    public void guardar(Vacante vacante) {
        vacanteRepo.save(vacante);
    }

    public Vacante buscarPorId(Long id) {
        return vacanteRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Vacante no encontrada"));
    }

    public void eliminar(Long id) {
        vacanteRepo.deleteById(id);
    }
}
