package Estructuras;

public class Pila {
    private Nodo cima;

    public void insertar(Object dato) {
        Nodo nuevo = new Nodo(dato);
        nuevo.siguiente = cima;
        cima = nuevo;
    }

    public Object quitar() {
        if (cima == null) return null;
        Object dato = cima.dato;
        cima = cima.siguiente;
        return dato;
    }

    public Object verTope() {
        return (cima != null) ? cima.dato : null;
    }
}
