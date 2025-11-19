package Modelos;

import Estructuras.Pila;

public class Estudiante {
    public int id;
    public String nombre;
    private Pila tareasPendientes = new Pila();

    public Estudiante(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public void agregarTarea(Tarea tarea) {
        tareasPendientes.insertar(tarea);
    }

    public Tarea completarUltimaTarea() {
        return (Tarea) tareasPendientes.quitar();
    }

    public Tarea verProximaTarea() {
        return (Tarea) tareasPendientes.verTope();
    }
}
