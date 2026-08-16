package Usuario;


public class NodoUsuario {

    public ClaseUsuario dato;
    public NodoUsuario siguiente;

    public NodoUsuario(ClaseUsuario dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}
