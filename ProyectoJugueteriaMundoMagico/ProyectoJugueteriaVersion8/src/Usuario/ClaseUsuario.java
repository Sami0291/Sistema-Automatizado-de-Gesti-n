package Usuario;


public class ClaseUsuario {

    private String nombre;
    private String apellido;
    private String cargo;      // "Administrador", "Ventas" o "Almacen"
    private String usuario;    
    private String contrasena;

    public ClaseUsuario(String nombre, String apellido, String cargo, String usuario, String contrasena) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.cargo = cargo;
        this.usuario = usuario;
        this.contrasena = contrasena;
    }

    
    public String getNombre()    { return nombre; }
    public String getApellido()  { return apellido; }
    public String getCargo()     { return cargo; }
    public String getUsuario()   { return usuario; }
    public String getContrasena(){ return contrasena; }

    // Setters editar
    public void setNombre(String nombre)       { this.nombre = nombre; }
    public void setApellido(String apellido)   { this.apellido = apellido; }
    public void setCargo(String cargo)         { this.cargo = cargo; }
    public void setUsuario(String usuario)     { this.usuario = usuario; }
    public void setContrasena(String c)        { this.contrasena = c; }
}
