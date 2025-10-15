package patrones.estructural.composite;

import java.util.ArrayList;
import java.util.List;

/**
 * Composite en el patrón Composite
 * Representa una categoría que puede contener productos y subcategorías
 */
public class Categoria extends ComponenteCatalogo {
    private List<ComponenteCatalogo> hijos;

    public Categoria(String nombre) {
        super(nombre, 0.0); // Las categorías no tienen precio propio
        this.hijos = new ArrayList<>();
    }

    @Override
    public void agregar(ComponenteCatalogo componente) {
        hijos.add(componente);
    }

    @Override
    public void remover(ComponenteCatalogo componente) {
        hijos.remove(componente);
    }

    @Override
    public void mostrarDetalle(int nivel) {
        String indent = obtenerIndentacion(nivel);
        System.out.println(indent + "[Categoría] " + nombre + " (Total: $" +
                          String.format("%.2f", getPrecioTotal()) + ")");

        for (ComponenteCatalogo hijo : hijos) {
            hijo.mostrarDetalle(nivel + 1);
        }
    }

    @Override
    public double getPrecioTotal() {
        double total = 0.0;
        for (ComponenteCatalogo hijo : hijos) {
            total += hijo.getPrecioTotal();
        }
        return total;
    }

    public int getCantidadProductos() {
        int cantidad = 0;
        for (ComponenteCatalogo hijo : hijos) {
            if (hijo instanceof ProductoItem) {
                cantidad++;
            } else if (hijo instanceof Categoria) {
                cantidad += ((Categoria) hijo).getCantidadProductos();
            }
        }
        return cantidad;
    }

    public List<ComponenteCatalogo> getHijos() {
        return new ArrayList<>(hijos);
    }
}
