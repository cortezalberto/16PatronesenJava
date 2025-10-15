package patrones.comportamiento.template;

/**
 * Implementación concreta para pedidos nacionales
 * Personaliza el procesamiento para envíos dentro del país
 */
public class ProcesadorPedidoNacional extends ProcesadorPedido {

    @Override
    protected void calcularCostos(double monto) {
        System.out.println("[3] Calculando costos para pedido NACIONAL...");
        double impuesto = monto * 0.16; // IVA 16%
        double envio = 5.00; // Envío nacional fijo
        double total = monto + impuesto + envio;

        System.out.printf("    Subtotal: $%.2f\n", monto);
        System.out.printf("    IVA (16%%): $%.2f\n", impuesto);
        System.out.printf("    Envío: $%.2f\n", envio);
        System.out.printf("    ✓ Total: $%.2f\n", total);
    }

    @Override
    protected void prepararEnvio() {
        System.out.println("[4] Preparando envío NACIONAL...");
        System.out.println("    - Empaquetando productos");
        System.out.println("    - Generando guía de envío nacional");
        System.out.println("    - Courier asignado: Estafeta/DHL Nacional");
        System.out.println("    - Tiempo estimado: 3-5 días hábiles");
        System.out.println("    ✓ Envío preparado");
    }

    @Override
    protected void notificarCliente(String numeroPedido) {
        System.out.println("[5] Notificando al cliente (Nacional)...");
        System.out.println("    ✓ Email enviado");
        System.out.println("    ✓ SMS con número de rastreo enviado");
    }
}
