
package Ventas;

public class ListaEnlazadaVenta {
    public NodoVenta inicio;

    public ListaEnlazadaVenta() {
        inicio = null;
    }

    public void agregar(ClaseVenta v) {
        NodoVenta nuevo = new NodoVenta(v);
        if (inicio == null) {
            inicio = nuevo;
        } else {
            NodoVenta aux = inicio;
            while (aux.siguiente != null) {
                aux = aux.siguiente;
            }
            aux.siguiente = nuevo;
        }
    }
}
