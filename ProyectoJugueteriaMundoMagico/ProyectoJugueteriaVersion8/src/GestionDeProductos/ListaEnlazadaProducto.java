
package GestionDeProductos;

public class ListaEnlazadaProducto {
    public NodoProducto inicio;

    public ListaEnlazadaProducto() {
        this.inicio = null;
    }

    // Agregamos el producto al final de la lista
    public void agregarProducto(ClaseProducto p) {
        NodoProducto nuevo = new NodoProducto(p);
        if (inicio == null) {
            inicio = nuevo;
        } else {
            NodoProducto aux = inicio;
            while (aux.siguiente != null) {
                aux = aux.siguiente;
            }
            aux.siguiente = nuevo;
        }
    }

    // Buscamos el producto por nombre
    public NodoProducto buscarProducto(String nombre) {
        NodoProducto aux = inicio;
        while (aux != null) {
            if (aux.dato.getNombre().equalsIgnoreCase(nombre)) {
                return aux;
            }
            aux = aux.siguiente;
        }
        return null;
    }

    // Eliminamos producto por nombre
    public boolean eliminarProducto(String nombre) {
        if (inicio == null){
            return false;
        }

        if (inicio.dato.getNombre().equalsIgnoreCase(nombre)) {
            inicio = inicio.siguiente;
            return true;
        }

        NodoProducto aux = inicio;
        while (aux.siguiente != null) {
            if (aux.siguiente.dato.getNombre().equalsIgnoreCase(nombre)) {
                aux.siguiente = aux.siguiente.siguiente;
                return true;
            }
            aux = aux.siguiente;
        }
        return false;
    }
}
