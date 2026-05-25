package pe.unica.admision.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.unica.admision.Model.Proceso;

import java.util.List;

public interface ProcesoRepository  extends JpaRepository<Proceso,Long> {
    List<Proceso> findAllByOrderByFechaDesc();
}
