package Usuario;


public class ListaUsuarios {

    
    public static ListaEnlazadaUsuario lista = new ListaEnlazadaUsuario();

    
    static {
        // Usuario 1: Administrador
        lista.agregar(new ClaseUsuario("ADMINISTRADOR", "ADMINISTRADOR", "Administrador", "ADMIN", "123"));

        // Usuario 2: Empleado de Ventas
        lista.agregar(new ClaseUsuario("Sam", "Lino", "Ventas", "VENTAS1", "12345"));
    }
}
