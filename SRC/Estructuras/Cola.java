package Estructuras;

public class Cola {
    private Nodo inicio;
    private Nodo fin;

    public void insertar(Object dato) {
        Nodo nuevo = new Nodo(dato);
        if (fin != null) fin.siguiente = nuevo;
        fin = nuevo;
        if (inicio == null) inicio = nuevo;
    }

    public Object quitar() {
        if (inicio == null) return null;
        Object dato = inicio.dato;
        inicio = inicio.siguiente;
        if (inicio == null) fin = null;
        return dato;
    }

    public Object verPrimero() {
        return (inicio != null) ? inicio.dato : null;
    }
}
