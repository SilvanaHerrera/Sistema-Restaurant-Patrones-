public class SistemaRestaurant {
    public static void main(String[] args) {
        System.out.println("🐟 SISTEMA RESTAURANT - 3 PATRONES VISIBLES");
        System.out.println("🏭 FACTORY + 👀 OBSERVER + 🍱 COMPOSITE\n");
        
        // =====================
        // 👀 PATRÓN OBSERVER
        // =====================
        System.out.println("1. 👀 CONFIGURANDO OBSERVERS:");
        PersonalRestaurant raul = new PersonalRestaurant("Raul", "Cocina");
        PersonalRestaurant lucas = new PersonalRestaurant("Lucas", "Bartender");
        PersonalRestaurant jose = new PersonalRestaurant("Jose", "Administración");
        PersonalRestaurant maria = new PersonalRestaurant("Maria", "Mesero");
        
        Pedido pedido = new Pedido();
        pedido.agregarObservador(raul);
        pedido.agregarObservador(lucas);
        pedido.agregarObservador(jose);
        pedido.agregarObservador(maria);
        System.out.println("   ✅ 4 observadores registrados\n");
        
        // =====================
        // 🏭 PATRÓN FACTORY
        // =====================
        System.out.println("2. 🏭 CREANDO PRODUCTOS CON FACTORY:");
        
        // Productos individuales
        System.out.println("   📝 Productos individuales:");
        pedido.agregarProducto(ProductoFactory.crearTruchaFrita());
        pedido.agregarProducto(ProductoFactory.crearMojito());
        pedido.agregarProducto(ProductoFactory.crearSanMateo());
        
        // =====================
        // 🍱 PATRÓN COMPOSITE
        // =====================
        System.out.println("\n3. 🍱 AGREGANDO COMBOS CON COMPOSITE:");
        pedido.agregarProducto(ProductoFactory.crearPlatoFamiliar());
        
        // =====================
        // MOSTRAR RESULTADO
        // =====================
        System.out.println("\n4. 📊 RESUMEN DEL PEDIDO:");
        pedido.mostrarPedido();
        
        // =====================
        // 👀 PROBAR OBSERVER
        // =====================
        System.out.println("\n5. 🔄 PROBANDO NOTIFICACIONES OBSERVER:");
        
        System.out.println("\n   📥 Cambiando a PENDIENTE:");
        pedido.setEstado("PENDIENTE");
        
               
        System.out.println("\n   ✅ Cambiando a LISTO:");
        pedido.setEstado("LISTO");
        
        }
}