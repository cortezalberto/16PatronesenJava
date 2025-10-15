package patrones.comportamiento.iterator;

import java.util.ArrayList;
import java.util.List;

/**
 * ConcreteAggregate - Catálogo de productos que puede ser iterado
 */
public class Catalogo implements Aggregate<ItemCatalogo> {
    private List<ItemCatalogo> items;
    private String nombreCatalogo;

    public Catalogo(String nombreCatalogo) {
        this.nombreCatalogo = nombreCatalogo;
        this.items = new ArrayList<>();
    }

    public void agregarItem(ItemCatalogo item) {
        items.add(item);
    }

    public void removerItem(ItemCatalogo item) {
        items.remove(item);
    }

    public int getTamanio() {
        return items.size();
    }

    public String getNombreCatalogo() {
        return nombreCatalogo;
    }

    /**
     * Crea un iterador simple que recorre todos los items
     */
    @Override
    public Iterator<ItemCatalogo> crearIterator() {
        return new CatalogoIterator(items);
    }

    /**
     * Crea un iterador que filtra por categoría
     */
    public Iterator<ItemCatalogo> crearIteratorPorCategoria(String categoria) {
        return new CatalogoIteratorPorCategoria(items, categoria);
    }

    /**
     * Crea un iterador que filtra por disponibilidad en stock
     */
    public Iterator<ItemCatalogo> crearIteratorEnStock() {
        return new CatalogoIteratorEnStock(items);
    }

    /**
     * Crea un iterador que filtra por rango de precio
     */
    public Iterator<ItemCatalogo> crearIteratorPorPrecio(double precioMin, double precioMax) {
        return new CatalogoIteratorPorPrecio(items, precioMin, precioMax);
    }

    /**
     * Crea un iterador que ordena por popularidad
     */
    public Iterator<ItemCatalogo> crearIteratorPorPopularidad() {
        return new CatalogoIteratorPorPopularidad(items);
    }

    public void mostrarCatalogo() {
        System.out.println("\n╔══════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║  📚 CATÁLOGO: " + String.format("%-58s", nombreCatalogo) + "║");
        System.out.println("╠══════════════════════════════════════════════════════════════════════════╣");
        System.out.println(String.format("║  %-30s %-10s %-12s %-10s %-6s ║",
            "Producto", "Precio", "Categoría", "Rating", "Stock"));
        System.out.println("╠══════════════════════════════════════════════════════════════════════════╣");

        for (ItemCatalogo item : items) {
            String estrellas = "★".repeat(item.getPopularidad()) + "☆".repeat(5 - item.getPopularidad());
            String stock = item.isEnStock() ? "✓" : "✗";
            System.out.println(String.format("║  %-30s $%-9.2f %-12s %-10s %-6s ║",
                item.getNombre(), item.getPrecio(), item.getCategoria(), estrellas, stock));
        }

        System.out.println("╚══════════════════════════════════════════════════════════════════════════╝");
        System.out.println("Total de productos: " + items.size() + "\n");
    }
}
