package patrones.estructural.adapter;

/**
 * Sistema externo DHL (Adaptee)
 * API externa que usa kilogramos
 */
public class SistemaDHL {

    public void shipPackage(String destination, double weightKg) {
        System.out.println("DHL: Enviando paquete a " + destination);
        System.out.println("DHL: Peso del paquete: " + weightKg + " kg");
    }

    public double calculateShippingPrice(double weightKg, String zone) {
        // Tarifa base de DHL: $8 + $2 por kg
        return 8.0 + (weightKg * 2.0);
    }

    public String trackingStatus() {
        return "DHL: Paquete en tránsito";
    }
}
