
package Historial;

public class NodoHistorial {
    public ClaseHistorial dato;
    public NodoHistorial siguiente;

    public NodoHistorial(ClaseHistorial dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}
