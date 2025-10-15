package patrones.estructural.composite;

/**
 * Componente base para el patrón Composite
 * Define operaciones comunes para hojas y composites
 */
public abstract class ComponenteCatalogo {
    protected String nombre;
    protected double precio;

    public ComponenteCatalogo(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public abstract void mostrarDetalle(int nivel);
    public abstract double getPrecioTotal();

    // Operaciones por defecto para gestionar hijos (opcional)
    public void agregar(ComponenteCatalogo componente) {
        throw new UnsupportedOperationException("Operación no soportada");
    }

    public void remover(ComponenteCatalogo componente) {
        throw new UnsupportedOperationException("Operación no soportada");
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    protected String obtenerIndentacion(int nivel) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < nivel; i++) {
            sb.append("  ");
        }
        return sb.toString();
    }
}
