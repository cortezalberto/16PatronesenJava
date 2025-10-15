package patrones.estructural.adapter;

/**
 * Sistema externo FedEx (Adaptee)
 * API externa que usa libras
 */
public class SistemaFedEx {

    public void sendShipment(String address, double pounds) {
        System.out.println("FedEx: Procesando envío a " + address);
        System.out.println("FedEx: Peso del envío: " + pounds + " lbs");
    }

    public double getQuote(double pounds) {
        // Tarifa de FedEx: $10 + $1.50 por libra
        return 10.0 + (pounds * 1.5);
    }

    public String checkStatus() {
        return "FedEx: En camino al destino";
    }
}
