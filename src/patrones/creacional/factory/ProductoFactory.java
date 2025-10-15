package patrones.creacional.factory;

/**
 * Patrón Factory - Fábrica de productos
 */
public class ProductoFactory {

    public static Libro crearLibro(String nombre, double precio, String autor) {
        return new Libro(nombre, precio, autor);
    }

    public static Electronico crearElectronico(String nombre, double precio, int garantiaMeses) {
        return new Electronico(nombre, precio, garantiaMeses);
    }

    public static Producto crearProducto(String tipo, String nombre, double precio, String extra) {
        switch (tipo.toLowerCase()) {
            case "libro":
                return new Libro(nombre, precio, extra);
            case "electronico":
                int garantia = Integer.parseInt(extra);
                return new Electronico(nombre, precio, garantia);
            default:
                throw new IllegalArgumentException("Tipo de producto no válido: " + tipo);
        }
    }
}
