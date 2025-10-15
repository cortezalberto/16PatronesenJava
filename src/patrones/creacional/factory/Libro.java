package patrones.creacional.factory;

/**
 * Producto concreto - Libro
 */
public class Libro extends Producto {
    private String autor;

    public Libro(String nombre, double precio, String autor) {
        super(nombre, precio);
        this.autor = autor;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Libro: " + nombre + " | Autor: " + autor + " | Precio: $" + precio);
    }

    public String getAutor() {
        return autor;
    }
}
