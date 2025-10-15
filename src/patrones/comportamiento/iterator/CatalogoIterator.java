package patrones.comportamiento.iterator;

import java.util.List;

/**
 * ConcreteIterator - Iterador básico que recorre todos los items
 */
public class CatalogoIterator implements Iterator<ItemCatalogo> {
    private List<ItemCatalogo> items;
    private int posicion;

    public CatalogoIterator(List<ItemCatalogo> items) {
        this.items = items;
        this.posicion = 0;
    }

    @Override
    public boolean hasNext() {
        return posicion < items.size();
    }

    @Override
    public ItemCatalogo next() {
        if (!hasNext()) {
            return null;
        }
        ItemCatalogo item = items.get(posicion);
        posicion++;
        return item;
    }

    @Override
    public void reset() {
        posicion = 0;
    }
}
