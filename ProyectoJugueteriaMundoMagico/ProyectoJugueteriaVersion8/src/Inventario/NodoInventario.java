
package Inventario;


public class NodoInventario {
  
    public ClaseInventario dato;
    public NodoInventario siguiente;

    public NodoInventario(ClaseInventario dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}
