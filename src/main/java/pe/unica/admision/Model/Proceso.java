package pe.unica.admision.Model;


import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table (name = "procesos")
public class Proceso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime fecha;

    private int totalPostulantes;


    @OneToMany(mappedBy = "proceso", cascade = CascadeType.ALL)
    private List<Resultado> resultados;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public int getTotalPostulantes() {
        return totalPostulantes;
    }

    public void setTotalPostulantes(int totalPostulantes) {
        this.totalPostulantes = totalPostulantes;
    }
}
