
package Inventario;

public class ListaEnlazadaInventario {

  public NodoInventario inicio;

    public ListaEnlazadaInventario() {
        inicio = null;
    }

    public void agregar(ClaseInventario dato) {
        NodoInventario nuevo = new NodoInventario(dato);

        if (inicio == null) {
            inicio = nuevo;
        } else {
            NodoInventario aux = inicio;

            while (aux.siguiente != null) {
                aux = aux.siguiente;
            }
            aux.siguiente = nuevo;
        }
    }

    public void eliminarPorPosicion(int pos) {
        if (inicio == null){
            return;
        }

        if (pos == 0) {
            inicio = inicio.siguiente;
            return;
        }

        NodoInventario aux = inicio;
        int i = 0;

        while (aux != null && i < pos - 1) {
            aux = aux.siguiente;
            i++;
        }

        if (aux != null && aux.siguiente != null) {
            aux.siguiente = aux.siguiente.siguiente;
        }
    }
}
