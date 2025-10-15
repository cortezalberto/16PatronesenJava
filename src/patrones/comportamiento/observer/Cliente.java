package patrones.comportamiento.observer;

/**
 * Patrón Observer - ConcreteObserver (Cliente)
 */
public class Cliente implements Observer {
    private String nombre;

    public Cliente(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void actualizar(String mensaje) {
        System.out.println("Cliente " + nombre + " recibió notificación: " + mensaje);
    }

    public String getNombre() {
        return nombre;
    }
}
