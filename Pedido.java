import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private List<ComponenteProducto> productos = new ArrayList<>();
    private List<Notificable> observadores = new ArrayList<>();
    private String estado;
    
    public Pedido() {
        this.estado = "PENDIENTE";
    }
    
    // MÉTODOS COMPOSITE - Ahora acepta ComponenteProducto
    public void agregarProducto(ComponenteProducto producto) {
        productos.add(producto);
        System.out.println("✅ " + producto.getNombre() + " agregado al pedido");
    }
    
    public double calcularTotal() {
        return productos.stream().mapToDouble(ComponenteProducto::getPrecio).sum();
    }
    
    public void mostrarPedido() {
        System.out.println("\n📋 PEDIDO - Estado: " + estado);
        productos.forEach(p -> 
            System.out.println("  - " + p.getNombre() + " | S/" + p.getPrecio()));
        System.out.println("💵 Total: S/" + calcularTotal());
    }
    
    // Métodos Observer
    public void agregarObservador(Notificable observador) {
        observadores.add(observador);
    }
    
    public void eliminarObservador(Notificable observador) {
        observadores.remove(observador);
    }   
    private void notificarObservadores(String mensaje) { 
        System.out.println("\n🔔 NOTIFICANDO OBSERVADORES:");
        for (Notificable obs : observadores) {
            obs.actualizar(mensaje, this);
        }
        System.out.println("--- Fin de notificaciones ---");
    }
   // Cambiar estado notifica automáticamente
      public void setEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
        notificarObservadores("Pedido cambió a: " + nuevoEstado); 
    }       
    // Getters
    public String getEstado() { return estado; }
    public List<ComponenteProducto> getProductos() { return productos; }
}