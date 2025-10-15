package patrones.comportamiento.iterator;

import java.util.ArrayList;
import java.util.List;

/**
 * ConcreteIterator - Iterador que filtra por categoría
 */
public class CatalogoIteratorPorCategoria implements Iterator<ItemCatalogo> {
    private List<ItemCatalogo> itemsFiltrados;
    private int posicion;

    public CatalogoIteratorPorCategoria(List<ItemCatalogo> items, String categoria) {
        this.itemsFiltrados = new ArrayList<>();
        this.posicion = 0;

        // Filtrar items por categoría
        for (ItemCatalogo item : items) {
            if (item.getCategoria().equalsIgnoreCase(categoria)) {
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
