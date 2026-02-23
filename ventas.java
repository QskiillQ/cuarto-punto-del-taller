public class ventas {
    private String nombre;
    private int venta;
    public ventas(String nombre, int venta) {
        this.nombre = nombre;
        this.venta = venta;
    }
    
    public ventas() {
    }

    public String getNombre() {
        return nombre;
    }
    public ventas setNombre(String nombre) {
        this.nombre = nombre;
        return null;
    }
    public int getVenta() {
        return venta;
    }
    public void setVenta(int venta) {
        this.venta = venta;
    }
    
}
