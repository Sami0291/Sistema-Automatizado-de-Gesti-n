
package Historial;


public class ClaseHistorial {

    private String cliente;
    private String tipo;
    private String fecha;
    private String hora;
    private String motivo;
    private int    cantidad;
    private String producto; 

    public ClaseHistorial(String cliente, String tipo, String fecha, String hora,
                          String motivo, int cantidad, String producto) {
        this.cliente  = cliente;
        this.tipo     = tipo;
        this.fecha    = fecha;
        this.hora     = hora;
        this.motivo   = motivo;
        this.cantidad = cantidad;
        this.producto = producto;
    }

    public String getCliente()  { return cliente; }
    public String getTipo()     { return tipo; }
    public String getFecha()    { return fecha; }
    public String getHora()     { return hora; }
    public String getMotivo()   { return motivo; }
    public int    getCantidad() { return cantidad; }
    public String getProducto() { return producto; }

    
    public Object[] toArray() {
        return new Object[]{cliente, tipo, fecha, hora, motivo, cantidad, producto};
    }
}
