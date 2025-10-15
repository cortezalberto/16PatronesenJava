package patrones.estructural.adapter;

/**
 * Patrón Adapter - Interfaz Target
 * Define la interfaz unificada para todos los servicios de envío
 */
public interface ServicioEnvio {
    void enviarPaquete(String direccion, double peso);
    double calcularCosto(String direccion, double peso);
    String obtenerEstado();
}
