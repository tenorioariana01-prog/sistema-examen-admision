package pe.unica.admision.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.unica.admision.Model.Clave;

public interface ClaveRepository  extends JpaRepository<Clave,Long> {
    // Busca la clave por TEMA (M, N, O, X, Y, Z)
    // Es el método clave del sistema: cada postulante tiene un TEMA
    // y este método devuelve las 100 respuestas correctas para ese tema.
    Clave findByTema(String tema);

    // Busca por LITHO de la clave (identificador del cuadernillo de claves)
    Clave findByLitho(String litho);
}
