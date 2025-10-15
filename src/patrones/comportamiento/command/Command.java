package patrones.comportamiento.command;

/**
 * Command - Interfaz que declara el método de ejecución
 */
public interface Command {
    void ejecutar();
    void deshacer();
    String getDescripcion();
}
