
package Ventas;

public class NodoVenta {
     ClaseVenta dato;
    NodoVenta siguiente;

    public NodoVenta(ClaseVenta dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}
