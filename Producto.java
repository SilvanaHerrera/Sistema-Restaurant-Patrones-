public abstract class Producto {
    protected String nombre;
    protected double precio;
    protected String tipoPreparacion;
    protected boolean disponible;
    
    public Producto(String nombre, double precio, String tipoPreparacion) {
        this.nombre = nombre;
        this.precio = precio;
        this.tipoPreparacion = tipoPreparacion;
        this.disponible = true;
    }
    // Solo métodos de estado del producto
    public boolean verDisponibilidad() {
        return disponible;
    }
    public void marcarComoAgotado() {
        this.disponible = false;
    }
    public void marcarComoDisponible() {
        this.disponible = true;
    }
    // Getters
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public String getTipoPreparacion() { return tipoPreparacion; }
    public boolean isDisponible() { return disponible; }
}