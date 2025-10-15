package patrones.creacional.prototype;

/**
 * Interfaz Prototype para el patrón Prototype
 * Define el contrato para clonar objetos
 */
public interface Prototype<T> {
    /**
     * Crea una copia del objeto actual
     * @return Una nueva instancia con los mismos valores
     */
    T clonar();
}
