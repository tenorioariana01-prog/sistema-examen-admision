package pe.unica.admision.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pe.unica.admision.Model.Postulante;
import pe.unica.admision.Model.Resultado;

import java.util.List;
import java.util.Optional;

public interface PostulanteRepository  extends JpaRepository<Postulante,Long> {




    Optional<Postulante> findByCodigo(String codigo);
}
