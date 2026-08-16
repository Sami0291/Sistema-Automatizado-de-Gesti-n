package Usuario;


public class ListaEnlazadaUsuario {

    public NodoUsuario inicio;

    public ListaEnlazadaUsuario() {
        inicio = null; 
    }

    
    public void agregar(ClaseUsuario u) {
        NodoUsuario nuevo = new NodoUsuario(u);

        if (inicio == null) {
            inicio = nuevo;
        } else {
            NodoUsuario aux = inicio;
            while (aux.siguiente != null) {
                aux = aux.siguiente;
            }
            aux.siguiente = nuevo;
        }
    }

    // Busca un usuario por su nombre de usuario
    public ClaseUsuario buscarPorUsuario(String usuario) {
        NodoUsuario aux = inicio;

        while (aux != null) {
            if (aux.dato.getUsuario().equalsIgnoreCase(usuario)) {
                return aux.dato;
            }
            aux = aux.siguiente;
        }
        return null; 
    }

    
    public boolean editar(String usuarioOriginal, String nombre, String apellido,
                          String cargo, String usuario, String contrasena) {
        NodoUsuario aux = inicio;

        while (aux != null) {
            if (aux.dato.getUsuario().equalsIgnoreCase(usuarioOriginal)) {
                aux.dato.setNombre(nombre);
                aux.dato.setApellido(apellido);
                aux.dato.setCargo(cargo);
                aux.dato.setUsuario(usuario);
                aux.dato.setContrasena(contrasena);
                return true;
            }
            aux = aux.siguiente;
        }
        return false; 
    }

    // Eliminamos el usuario por su nombre de usuario.
    
    public boolean eliminar(String usuario) {
        if (inicio == null) {
            return false; 
        }

        
        if (inicio.dato.getUsuario().equalsIgnoreCase(usuario)) {
            inicio = inicio.siguiente;
            return true;
        }

        
        NodoUsuario aux = inicio;
        while (aux.siguiente != null) {
            if (aux.siguiente.dato.getUsuario().equalsIgnoreCase(usuario)) {
                aux.siguiente = aux.siguiente.siguiente; 
                return true;
            }
            aux = aux.siguiente;
        }
        return false; 
    }
}
