public class ProductoIndividual implements ComponenteProducto {
    private Producto producto;
    public ProductoIndividual(Producto producto) {
        this.producto = producto;
    }
    @Override 
    public double getPrecio() { 
        return producto.getPrecio(); 
    }
    @Override 
    public String getNombre() { 
        return producto.getNombre(); 
    }
    @Override 
    public void mostrar() { 
        System.out.println("  - " + producto.getNombre() + " | S/" + producto.getPrecio());
    }
}
