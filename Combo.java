import java.util.ArrayList;
import java.util.List;

public class Combo implements ComponenteProducto {
    private String nombre;
    private List<ComponenteProducto> items = new ArrayList<>();
    
    public Combo(String nombre) {
        this.nombre = nombre;
    }
    
    public void agregarItem(ComponenteProducto item) {
        items.add(item);
    }
    
    @Override
    public double getPrecio() {
        double total = items.stream().mapToDouble(ComponenteProducto::getPrecio).sum();
        return total * 0.85; // 15% descuento en combos
    }
    
    @Override
    public String getNombre() { 
        return nombre + " (COMBO)"; 
    }
    
    @Override
    public void mostrar() {
        System.out.println("🍱 " + getNombre() + " | S/" + getPrecio());
        System.out.println("   Contiene:");
        items.forEach(ComponenteProducto::mostrar);
    }
}