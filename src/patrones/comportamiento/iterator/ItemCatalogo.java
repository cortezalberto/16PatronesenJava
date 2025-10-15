package patrones.comportamiento.iterator;

/**
 * Elemento del catálogo - representa un producto en el catálogo
 */
public class ItemCatalogo {
    private String nombre;
    private double precio;
    private String categoria;
    private boolean enStock;
    private int popularidad; // 1-5 estrellas

    public ItemCatalogo(String nombre, double precio, String categoria, boolean enStock, int popularidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
        this.enStock = enStock;
        this.popularidad = Math.min(5, Math.max(1, popularidad)); // Entre 1 y 5
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public String getCategoria() {
        return categoria;
    }

    public boolean isEnStock() {
        return enStock;
    }

    public int getPopularidad() {
        return popularidad;
    }

    public void mostrarInfo() {
        String estrellas = "★".repeat(popularidad) + "☆".repeat(5 - popularidad);
        String stock = enStock ? "✓ En stock" : "✗ Agotado";
        System.out.println(String.format("%-30s $%-8.2f [%s] %s %s",
            nombre, precio, categoria, estrellas, stock));
    }

    @Override
    public String toString() {
        return nombre + " ($" + precio + ") - " + categoria;
    }
}
