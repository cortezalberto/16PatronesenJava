package patrones.creacional.prototype;

import java.util.HashMap;
import java.util.Map;

/**
 * Producto que implementa Prototype para permitir clonación
 * Útil para crear variantes de productos existentes
 */
public class ProductoPrototype implements Prototype<ProductoPrototype> {
    private String nombre;
    private double precio;
    private String categoria;
    private Map<String, String> especificaciones;

    public ProductoPrototype(String nombre, double precio, String categoria) {
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
        this.especificaciones = new HashMap<>();
    }

    // Constructor privado para clonación
    private ProductoPrototype(ProductoPrototype original) {
        this.nombre = original.nombre;
        this.precio = original.precio;
        this.categoria = original.categoria;
        // Clonación profunda del Map
        this.especificaciones = new HashMap<>(original.especificaciones);
    }

    @Override
    public ProductoPrototype clonar() {
        return new ProductoPrototype(this);
    }

    public void agregarEspecificacion(String clave, String valor) {
        this.especificaciones.put(clave, valor);
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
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

    public void mostrarInfo() {
        System.out.println("=== " + nombre + " ===");
        System.out.println("Categoría: " + categoria);
        System.out.printf("Precio: $%.2f\n", precio);
        if (!especificaciones.isEmpty()) {
            System.out.println("Especificaciones:");
            for (Map.Entry<String, String> entry : especificaciones.entrySet()) {
                System.out.println("  - " + entry.getKey() + ": " + entry.getValue());
            }
        }
    }
}
