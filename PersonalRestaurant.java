public class PersonalRestaurant implements Notificable {  
    private String nombre;
    private String rol;
    
    public PersonalRestaurant(String nombre, String rol) {
        this.nombre = nombre;
        this.rol = rol;
    }    
    @Override
    public void actualizar(String mensaje, Pedido pedido) {
        System.out.println("  👤 " + nombre + " de " + rol + 
                         " - Hay un pedido " + pedido.getEstado());
    }    
    // Getters
    public String getNombre() { return nombre; }
    public String getRol() { return rol; }
}