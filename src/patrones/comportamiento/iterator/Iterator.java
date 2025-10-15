package patrones.comportamiento.iterator;

/**
 * Iterator - Interfaz que define los métodos para recorrer una colección
 */
public interface Iterator<T> {
    boolean hasNext();
    T next();
    void reset();
}
