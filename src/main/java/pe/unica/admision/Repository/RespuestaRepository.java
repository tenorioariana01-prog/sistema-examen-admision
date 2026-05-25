package pe.unica.admision.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pe.unica.admision.Model.Respuesta;
import pe.unica.admision.Model.Resultado;

import java.util.List;

public interface RespuestaRepository  extends JpaRepository<Respuesta,Long> {
    Respuesta findByCodigo(String codigo);
    Respuesta findByLitho(String litho);

    @Query("SELECT r FROM Resultado r LEFT JOIN FETCH r.postulante WHERE r.postulante IS NOT NULL")
    List<Resultado> findAllConPostulante();
}
