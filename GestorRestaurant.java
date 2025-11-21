import java.util.ArrayList;
import java.util.List;

public class GestorRestaurant {
    private List<ComponenteProducto> menu = new ArrayList<>(); // Cambiar a ComponenteProducto
    
    // Cargar menú usando Factory
     public void cargarMenu() {
        menu.add(ProductoFactory.crearTruchaFrita());
        menu.add(ProductoFactory.crearTruchaPlancha());
        menu.add(ProductoFactory.crearCocaCola600ml());
        menu.add(ProductoFactory.crearMojito());
        menu.add(ProductoFactory.crearSanMateo());
    }
    
    public void mostrarMenu() {
        System.out.println("\n🍽️  MENÚ DEL RESTAURANT:");
        for (int i = 0; i < menu.size(); i++) {
            ComponenteProducto p = menu.get(i);
            System.out.println((i+1) + ". " + p.getNombre() + " | S/" + p.getPrecio());
        }
    }    
}