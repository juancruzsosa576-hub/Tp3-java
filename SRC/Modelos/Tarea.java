package Modelos;

public class Tarea {
    public String descripcion;
    public String materia;
    public String fechaLimite;
    public int prioridad;

    public Tarea(String descripcion, String materia, String fechaLimite, int prioridad) {
        this.descripcion = descripcion;
        this.materia = materia;
        this.fechaLimite = fechaLimite;
        this.prioridad = prioridad;
    }
}
