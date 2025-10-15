package patrones.estructural.adapter;

/**
 * Adaptador para FedEx
 * Adapta la API de FedEx (libras) a la interfaz ServicioEnvio
 */
public class AdaptadorFedEx implements ServicioEnvio {
    private SistemaFedEx sistemaFedEx;
    private static final double KG_TO_LBS = 2.20462; // 1 kg = 2.20462 lbs

    public AdaptadorFedEx(SistemaFedEx sistemaFedEx) {
        this.sistemaFedEx = sistemaFedEx;
    }

    @Override
    public void enviarPaquete(String direccion, double peso) {
        // Convertir kg a libras
        double pesoLibras = peso * KG_TO_LBS;
        sistemaFedEx.sendShipment(direccion, pesoLibras);
    }

    @Override
    public double calcularCosto(String direccion, double peso) {
        // Convertir kg a libras
        double pesoLibras = peso * KG_TO_LBS;
        return sistemaFedEx.getQuote(pesoLibras);
    }

    @Override
    public String obtenerEstado() {
        return sistemaFedEx.checkStatus();
    }
}
