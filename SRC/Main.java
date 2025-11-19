import Modelos.*;
import Gestores.*;

public class Main {

    public static void main(String[] args) {
        Estudiante e = new Estudiante(1, "Juan");
        Profesor p = new Profesor("Carlos");

        e.agregarTarea(new Tarea("TP Programación", "Programación", "2025-11-22", 2));
        p.agregarEstudianteACola(new TurnoConsulta("Juan", "Duda sobre parciales", "10:30", 15));

        HistorialCambios hist = new HistorialCambios();
        hist.registrarCambio(new CambioNota(1, 101, 6, 9));

        GestorInscripciones gestor = new GestorInscripciones();
        gestor.agregarSolicitud(new SolicitudInscripcion("Juan", "Matemática"));

        System.out.println("Programa ejecutado correctamente.");
    }
}
