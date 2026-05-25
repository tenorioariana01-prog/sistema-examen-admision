package pe.unica.admision.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table (name = "vacantes")
public class Vacante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "La facultad es obligatoria")
    @Column(name = "facultad", length = 100)
    private String facultad;

    @NotBlank(message = "La carrera es obligatoria")
    @Column(name = "carrera", length = 100, unique = true)
    private String carrera;

    @NotNull(message = "El número de vacantes es obligatorio")
    @Min(value = 1, message = "Debe haber al menos 1 vacante")
    @Column(name = "num_vacantes")
    private Integer numVacantes;

    public Vacante() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFacultad() { return facultad; }
    public void setFacultad(String facultad) { this.facultad = facultad; }
    public String getCarrera() { return carrera; }
    public void setCarrera(String carrera) { this.carrera = carrera; }
    public Integer getNumVacantes() { return numVacantes; }
    public void setNumVacantes(Integer numVacantes) { this.numVacantes = numVacantes; }

}
