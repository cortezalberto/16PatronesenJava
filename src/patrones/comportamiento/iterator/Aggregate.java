package patrones.comportamiento.iterator;

/**
 * Aggregate - Interfaz que define el método para crear un iterador
 */
public interface Aggregate<T> {
    Iterator<T> crearIterator();
}
