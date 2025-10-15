package patrones.comportamiento.iterator;

import java.util.ArrayList;
import java.util.List;

/**
 * ConcreteIterator - Iterador que filtra productos en stock
 */
public class CatalogoIteratorEnStock implements Iterator<ItemCatalogo> {
    private List<ItemCatalogo> itemsFiltrados;
    private int posicion;

    public CatalogoIteratorEnStock(List<ItemCatalogo> items) {
        this.itemsFiltrados = new ArrayList<>();
        this.posicion = 0;

        // Filtrar solo items en stock
        for (ItemCatalogo item : items) {
            if (item.isEnStock()) {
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
