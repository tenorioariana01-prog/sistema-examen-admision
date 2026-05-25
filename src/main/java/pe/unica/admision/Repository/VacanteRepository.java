package pe.unica.admision.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.unica.admision.Model.Vacante;

public interface VacanteRepository  extends JpaRepository<Vacante,Long> {
    Vacante findByCarrera(String carrera);


}
