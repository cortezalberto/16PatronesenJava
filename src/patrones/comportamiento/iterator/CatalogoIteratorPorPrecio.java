package patrones.comportamiento.iterator;

import java.util.ArrayList;
import java.util.List;

/**
 * ConcreteIterator - Iterador que filtra por rango de precio
 */
public class CatalogoIteratorPorPrecio implements Iterator<ItemCatalogo> {
    private List<ItemCatalogo> itemsFiltrados;
    private int posicion;

    public CatalogoIteratorPorPrecio(List<ItemCatalogo> items, double precioMin, double precioMax) {
        this.itemsFiltrados = new ArrayList<>();
        this.posicion = 0;

        // Filtrar items por rango de precio
        for (ItemCatalogo item : items) {
            if (item.getPrecio() >= precioMin && item.getPrecio() <= precioMax) {
                itemsFiltrados.add(item);
            }
        }
    }

    @Override
    public boolean hasNext() {
        return posicion < itemsFiltrados.size();
    }

    @Override
    public ItemCatalogo next() {
        if (!hasNext()) {
            return null;
        }
        ItemCatalogo item = itemsFiltrados.get(posicion);
        posicion++;
        return item;
    }

    @Override
    public void reset() {
        posicion = 0;
    }
}
