package patrones.estructural.adapter;

/**
 * Adaptador para DHL
 * Adapta la API de DHL (kilogramos) a la interfaz ServicioEnvio
 */
public class AdaptadorDHL implements ServicioEnvio {
    private SistemaDHL sistemaDHL;

    public AdaptadorDHL(SistemaDHL sistemaDHL) {
        this.sistemaDHL = sistemaDHL;
    }

    @Override
    public void enviarPaquete(String direccion, double peso) {
        // peso ya está en kg, no necesita conversión
        sistemaDHL.shipPackage(direccion, peso);
    }

    @Override
    public double calcularCosto(String direccion, double peso) {
        return sistemaDHL.calculateShippingPrice(peso, "nacional");
    }

    @Override
    public String obtenerEstado() {
        return sistemaDHL.trackingStatus();
    }
}
