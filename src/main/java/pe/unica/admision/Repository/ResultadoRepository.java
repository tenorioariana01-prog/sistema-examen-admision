package pe.unica.admision.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pe.unica.admision.Model.Resultado;

import java.util.List;

public interface ResultadoRepository  extends JpaRepository<Resultado,Long> {
    Resultado findByCodigo(String codigo);
    List<Resultado> findByCarrera(String carrera);
    List<Resultado> findByPuntajeTotalGreaterThanEqual(double puntaje);
    List<Resultado> findByFacultad(String facultad);

    @Query("SELECT r FROM Resultado r LEFT JOIN FETCH r.postulante")
    List<Resultado> findAllConPostulante();


}
