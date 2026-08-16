
package GestionDeProductos;

public class ClaseProducto {
    private String nombre;
    private String edad;
    private String material;
    private String garantia;
    private String pais;

    public ClaseProducto(String nombre, String edad, String material, String garantia, String pais) {
        this.nombre = nombre;
        this.edad = edad;
        this.material = material;
        this.garantia = garantia;
        this.pais = pais;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEdad() {
        return edad;
    }

    public String getMaterial() {
        return material;
    }

    public String getGarantia() {
        return garantia;
    }

    public String getPais() {
        return pais;
    }

    
}