
package Ventas;


// El total es calculado automáticamente según el método de pago.
public class ClaseVenta {

    private String cliente;
    private String dni;
    private String fecha;
    private String hora;
    private String cajero;
    private String producto;     
    private String tipoProducto; 
    private String metodoPago;   // "EFECTIVO", "TARJETA", "YAPE / PLIN"
    private int    cantidad;
    private double precio;
    private double total;        // calculado automáticamente

    public ClaseVenta(String cliente, String dni, String fecha, String hora,
                      String cajero, String producto, String tipoProducto,
                      String metodoPago, int cantidad, double precio) {
        this.cliente      = cliente;
        this.dni          = dni;
        this.fecha        = fecha;
        this.hora         = hora;
        this.cajero       = cajero;
        this.producto     = producto;
        this.tipoProducto = tipoProducto;
        this.metodoPago   = metodoPago;
        this.cantidad     = cantidad;
        this.precio       = precio;
        calcularTotal();
    }

    
    private void calcularTotal() {
        total = cantidad * precio;
        if (metodoPago.equalsIgnoreCase("TARJETA")) {
            total = total + total * 0.05;   // +5% por tarjeta
        } else if (metodoPago.equalsIgnoreCase("YAPE / PLIN")) {
            total = total + total * 0.025;  // +2.5% por Yape
        }
    }

    public String getCliente()      { return cliente; }
    public String getDni()          { return dni; }
    public String getFecha()        { return fecha; }
    public String getHora()         { return hora; }
    public String getCajero()       { return cajero; }
    public String getProducto()     { return producto; }
    public String getTipoProducto() { return tipoProducto; }
    public String getMetodoPago()   { return metodoPago; }
    public int    getCantidad()     { return cantidad; }
    public double getPrecio()       { return precio; }
    public double getTotal()        { return total; }
}
