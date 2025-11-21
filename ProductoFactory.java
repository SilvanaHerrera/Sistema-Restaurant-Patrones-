// PATRÓN FACTORY - Centraliza la creación de productos
public class ProductoFactory {
       
    // PRODUCTOS INDIVIDUALES - 
    public static ComponenteProducto crearTruchaFrita() {
        return new ProductoIndividual(new Comida("Trucha Frita Personal", 40));
    }
    
    public static ComponenteProducto crearTruchaPlancha() {
        return new ProductoIndividual(new Comida("Trucha a la Plancha Personal", 40));
    }
    
       
    public static ComponenteProducto crearCocaCola600ml() {
        return new ProductoIndividual(new BebidaBotella("Coca Cola 600ml", 8));
    }
    
    public static ComponenteProducto crearMojito() {
        return new ProductoIndividual(new BebidaBar("Cerveza Huari", 22));
    }
    
    public static ComponenteProducto crearSanMateo() {
        return new ProductoIndividual(new BebidaBar("Cerezol Herbert", 35));
    }

  
    // COMBOS - PATRÓN COMPOSITE
    public static ComponenteProducto crearPlatoFamiliar() {
        Combo platoFamiliar = new Combo("Plato Familiar Trucha");
        platoFamiliar.agregarItem(crearTruchaFrita());
        platoFamiliar.agregarItem(crearTruchaPlancha());
        platoFamiliar.agregarItem(crearTruchaFrita());
        platoFamiliar.agregarItem(crearTruchaPlancha());
        platoFamiliar.agregarItem(new ProductoIndividual(new Comida("Guarnición Yuca", 8)));
        platoFamiliar.agregarItem(new ProductoIndividual(new Comida("Guarnición Arroz", 4)));
        return platoFamiliar;
    }
        
}