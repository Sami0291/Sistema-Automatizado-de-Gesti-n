
package Historial;


public class ListaEnlazadaHistorial {
    public NodoHistorial inicio;

    public ListaEnlazadaHistorial() {
        inicio = null;
    }

    public void agregar(ClaseHistorial h) {
        NodoHistorial nuevo = new NodoHistorial(h);
        if (inicio == null) {
            inicio = nuevo;
        } else {
            NodoHistorial aux = inicio;
            while (aux.siguiente != null) {
                aux = aux.siguiente;
            }
            aux.siguiente = nuevo;
        }
    }

    public boolean eliminar(int pos) {
        if (inicio == null) {
            return false; 
        }
        
        if (pos == 0) {
            inicio = inicio.siguiente;
            return true;
        }
        NodoHistorial aux = inicio;
        for (int i = 0; aux != null && i < pos - 1; i++) {
            aux = aux.siguiente;
        }
        
        if (aux == null || aux.siguiente == null) {
            return false;
        }

        aux.siguiente = aux.siguiente.siguiente;
        return true;
    }

    public NodoHistorial getInicio() {
        return inicio;
    }
}
