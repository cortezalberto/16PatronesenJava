package patrones.estructural.adapter;

/**
 * Sistema externo Correos (Adaptee)
 * API externa que usa gramos
 */
public class SistemaCorreos {

    public void enviar(String destino, double gramos) {
        System.out.println("Correos: Preparando envío para " + destino);
        System.out.println("Correos: Peso: " + gramos + " gramos");
    }

    public double precio(double gramos) {
        // Tarifa de Correos: $5 base + $0.01 por gramo
        return 5.0 + (gramos * 0.01);
    }

    public String estado() {
        return "Correos: Paquete en oficina de distribución";
    }
}
