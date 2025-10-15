package patrones.comportamiento.observer;

import java.util.ArrayList;
import java.util.List;

/**
 * Patrón Observer - Sujeto observable (Tienda)
 */
public class Tienda {
    private String nombre;
    private List<Observer> clientes;

    public Tienda(String nombre) {
        this.nombre = nombre;
        this.clientes = new ArrayList<>();
    }

    public void suscribir(Observer cliente) {
        clientes.add(cliente);
        System.out.println("Cliente suscrito a la tienda " + nombre);
    }

    public void desuscribir(Observer cliente) {
        clientes.remove(cliente);
        System.out.println("Cliente desuscrito de la tienda " + nombre);
    }

    public void notificarClientes(String mensaje) {
        System.out.println("\n--- Notificando a " + clientes.size() + " clientes ---");
        for (Observer cliente : clientes) {
            cliente.actualizar(mensaje);
        }
    }

    public void nuevaOferta(String descripcion) {
        System.out.println("\n¡Nueva oferta en " + nombre + "!");
        notificarClientes("Nueva oferta: " + descripcion);
    }
}
