package Gestores;

import Estructuras.Pila;
import Modelos.CambioNota;

public class HistorialCambios {
    private Pila historial = new Pila();

    public void registrarCambio(CambioNota cambio) {
        historial.insertar(cambio);
    }

    public CambioNota deshacerUltimoCambio() {
        return (CambioNota) historial.quitar();
    }
}
