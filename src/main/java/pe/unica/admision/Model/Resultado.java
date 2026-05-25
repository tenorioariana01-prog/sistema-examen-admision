package pe.unica.admision.Model;


import jakarta.persistence.*;

@Entity
@Table (name = "resultados")
public class Resultado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "codigo", length = 8)
    private String codigo;

    @ManyToOne
    @JoinColumn(name = "postulante_id")
    private Postulante postulante;  // relación con Postulante

    @ManyToOne
    @JoinColumn(name = "proceso_id")
    private Proceso proceso;

    @Column(name = "correctas")
    private int correctas;

    @Column(name = "incorrectas")
    private int incorrectas;

    @Column(name = "en_blanco")
    private int enBlanco;

    @Column(name = "puntaje_total")
    private double puntajeTotal;

    @Column(name = "merito")
    private int merito;

    @Column(name = "condicion", length = 20)
    private String condicion;

    @Column(name = "carrera", length = 100)
    private String carrera;

    @Column(name = "facultad", length = 100)
    private String facultad;

    public Resultado() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public int getCorrectas() { return correctas; }
    public void setCorrectas(int correctas) { this.correctas = correctas; }
    public int getIncorrectas() { return incorrectas; }
    public void setIncorrectas(int incorrectas) { this.incorrectas = incorrectas; }
    public int getEnBlanco() { return enBlanco; }
    public void setEnBlanco(int enBlanco) { this.enBlanco = enBlanco; }
    public Postulante getPostulante() {
        return postulante;
    }
    public void setPostulante(Postulante postulante) {
        this.postulante = postulante;
    }
    public double getPuntajeTotal() { return puntajeTotal; }
    public void setPuntajeTotal(double puntajeTotal) { this.puntajeTotal = puntajeTotal; }
    public int getMerito() { return merito; }
    public void setMerito(int merito) { this.merito = merito; }
    public String getCondicion() { return condicion; }
    public void setCondicion(String condicion) { this.condicion = condicion; }
    public String getCarrera() { return carrera; }
    public void setCarrera(String carrera) { this.carrera = carrera; }
    public String getFacultad() { return facultad; }
    public void setFacultad(String facultad) { this.facultad = facultad; }
}
