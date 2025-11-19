package Gestores;

import Estructuras.Cola;
import Modelos.SolicitudInscripcion;

public class GestorInscripciones {
    private Cola solicitudesPendientes = new Cola();

    public void agregarSolicitud(SolicitudInscripcion solicitud) {
        solicitudesPendientes.insertar(solicitud);
    }

    public SolicitudInscripcion procesarSiguienteSolicitud() {
        return (SolicitudInscripcion) solicitudesPendientes.quitar();
    }

    public SolicitudInscripcion verSiguienteSolicitud() {
        return (SolicitudInscripcion) solicitudesPendientes.verPrimero();
    }
}
