package patrones.estructural.composite;

/**
 * Hoja (Leaf) en el patrón Composite
 * Representa un producto individual en el catálogo
 */
public class ProductoItem extends ComponenteCatalogo {
    private String descripcion;

    public ProductoItem(String nombre, double precio, String descripcion) {
        super(nombre, precio);
        this.descripcion = descripcion;
    }

    @Override
    public void mostrarDetalle(int nivel) {
        String indent = obtenerIndentacion(nivel);
        System.out.printf("%s[Producto] %s - $%.2f\n", indent, nombre, precio);
        if (descripcion != null && !descripcion.isEmpty()) {
            System.out.println(indent + "  Descripción: " + descripcion);
        }
    }

    @Override
    public double getPrecioTotal() {
        return precio;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
