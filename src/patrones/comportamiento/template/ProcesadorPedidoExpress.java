package patrones.comportamiento.template;

/**
 * Implementación concreta para pedidos express
 * Personaliza el procesamiento para entregas rápidas
 */
public class ProcesadorPedidoExpress extends ProcesadorPedido {

    @Override
    protected void calcularCostos(double monto) {
        System.out.println("[3] Calculando costos para pedido EXPRESS...");
        double impuesto = monto * 0.16; // IVA 16%
        double envioExpress = 15.00; // Envío express premium
        double total = monto + impuesto + envioExpress;

        System.out.printf("    Subtotal: $%.2f\n", monto);
        System.out.printf("    IVA (16%%): $%.2f\n", impuesto);
        System.out.printf("    Envío Express: $%.2f\n", envioExpress);
        System.out.printf("    ✓ Total: $%.2f\n", total);
    }

    @Override
    protected void prepararEnvio() {
        System.out.println("[4] Preparando envío EXPRESS...");
        System.out.println("    - Prioridad ALTA en empaquetado");
        System.out.println("    - Etiqueta EXPRESS aplicada");
        System.out.println("    - Courier asignado: Servicio Express 24h");
        System.out.println("    - Tiempo estimado: 24-48 horas");
        System.out.println("    ✓ Envío express listo para despacho inmediato");
    }

    @Override
    protected void notificarCliente(String numeroPedido) {
        System.out.println("[5] Notificando al cliente (Express)...");
        System.out.println("    ✓ Email prioritario enviado");
        System.out.println("    ✓ SMS con hora estimada de entrega");
        System.out.println("    ✓ Notificación push activada para seguimiento en tiempo real");
    }

    // Pedidos express priorizan rapidez sobre verificaciones extensivas
    @Override
    protected void verificarInventario() {
        System.out.println("[1] Verificación RÁPIDA de inventario...");
        System.out.println("    ✓ Inventario confirmado (verificación express)");
    }
}
