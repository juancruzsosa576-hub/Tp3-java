package Modelos;

public class TurnoConsulta {
    public String estudiante;
    public String motivo;
    public String horaLlegada;
    public int duracionEstimada;

    public TurnoConsulta(String estudiante, String motivo, String horaLlegada, int duracionEstimada) {
        this.estudiante = estudiante;
        this.motivo = motivo;
        this.horaLlegada = horaLlegada;
        this.duracionEstimada = duracionEstimada;
    }
}
