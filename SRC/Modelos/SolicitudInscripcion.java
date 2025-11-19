package Modelos;

import java.util.Date;

public class SolicitudInscripcion {
    public String estudiante;
    public String materia;
    public Date fechaSolicitud;
    public String estado;

    public SolicitudInscripcion(String estudiante, String materia) {
        this.estudiante = estudiante;
        this.materia = materia;
        this.fechaSolicitud = new Date();
        this.estado = "pendiente";
    }
}
