package pe.unica.admision.Model;

public class ResultadoDTO {

    private String codigo;
    private int correctas;
    private int incorrectas;
    private int enBlanco;
    private double puntajeTotal;
    private int merito;

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public int getCorrectas() {
        return correctas;
    }

    public void setCorrectas(int correctas) {
        this.correctas = correctas;
    }

    public int getIncorrectas() {
        return incorrectas;
    }

    public void setIncorrectas(int incorrectas) {
        this.incorrectas = incorrectas;
    }

    public int getEnBlanco() {
        return enBlanco;
    }

    public void setEnBlanco(int enBlanco) {
        this.enBlanco = enBlanco;
    }

    public double getPuntajeTotal() {
        return puntajeTotal;
    }

    public void setPuntajeTotal(double puntajeTotal) {
        this.puntajeTotal = puntajeTotal;
    }

    public int getMerito() {
        return merito;
    }

    public void setMerito(int merito) {
        this.merito = merito;
    }
}
