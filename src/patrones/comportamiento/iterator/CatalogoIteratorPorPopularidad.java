package patrones.comportamiento.iterator;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import java.util.Comparator;

/**
 * ConcreteIterator - Iterador que ordena por popularidad (de mayor a menor)
 */
public class CatalogoIteratorPorPopularidad implements Iterator<ItemCatalogo> {
    private List<ItemCatalogo> itemsOrdenados;
    private int posicion;

    public CatalogoIteratorPorPopularidad(List<ItemCatalogo> items) {
        this.itemsOrdenados = new ArrayList<>(items);
        this.posicion = 0;

        // Ordenar por popularidad (de mayor a menor)
        Collections.sort(itemsOrdenados, new Comparator<ItemCatalogo>() {
            @Override
            public int compare(ItemCatalogo i1, ItemCatalogo i2) {
                return Integer.compare(i2.getPopularidad(), i1.getPopularidad());
            }
        });
    }

    @Override
    public boolean hasNext() {
        return posicion < itemsOrdenados.size();
    }

    @Override
    public ItemCatalogo next() {
        if (!hasNext()) {
            return null;
        }
        ItemCatalogo item = itemsOrdenados.get(posicion);
        posicion++;
        return item;
    }

    @Override
    public void reset() {
        posicion = 0;
    }
}
