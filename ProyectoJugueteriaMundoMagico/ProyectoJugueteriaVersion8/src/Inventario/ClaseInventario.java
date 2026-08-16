
package Inventario;


public class ClaseInventario {
    
    private String ubicacion;
    private String fechaIngreso;
    private int cantidad;
    private String producto;
    private String estado;
    private String categoria;

    public ClaseInventario(String ubicacion, String fechaIngreso, int cantidad, String producto, String estado, String categoria) {
        this.ubicacion = ubicacion;
        this.fechaIngreso = fechaIngreso;
        this.cantidad = cantidad;
        this.producto = producto;
        this.estado = estado;
        this.categoria = categoria;
    }

   

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public String getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(String fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String proveedor) {
        this.producto = proveedor;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
    
    
     @Override
    public String toString() {
        return "Ubicación: " + ubicacion +
               " | Fecha ingreso: " + fechaIngreso +
               " | Cantidad: " + cantidad +
               " | Producto: " + producto+
               " | Estado: " + estado +
               " | Categoría: " + categoria;
    }
    
}
