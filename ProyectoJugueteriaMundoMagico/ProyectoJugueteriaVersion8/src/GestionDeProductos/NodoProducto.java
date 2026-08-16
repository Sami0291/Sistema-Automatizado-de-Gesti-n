
package GestionDeProductos;


public class NodoProducto {
    public ClaseProducto dato;
    public NodoProducto siguiente;

    public NodoProducto(ClaseProducto dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}
