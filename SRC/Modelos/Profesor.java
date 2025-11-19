package Modelos;

import Estructuras.Cola;

public class Profesor {
    public String nombre;
    private Cola colaConsultas = new Cola();

    public Profesor(String nombre) {
        this.nombre = nombre;
    }

    public void agregarEstudianteACola(TurnoConsulta turno) {
        colaConsultas.insertar(turno);
    }

    public TurnoConsulta atenderSiguienteEstudiante() {
        return (TurnoConsulta) colaConsultas.quitar();
    }

    public TurnoConsulta verSiguienteEnCola() {
        return (TurnoConsulta) colaConsultas.verPrimero();
    }
}
