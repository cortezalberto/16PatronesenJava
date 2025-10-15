package patrones.comportamiento.template;

/**
 * Implementación concreta para pedidos internacionales
 * Personaliza el procesamiento para envíos fuera del país
 */
public class ProcesadorPedidoInternacional extends ProcesadorPedido {

    @Override
    protected void calcularCostos(double monto) {
        System.out.println("[3] Calculando costos para pedido INTERNACIONAL...");
        double impuesto = monto * 0.16; // IVA 16%
        double aranceles = monto * 0.10; // Aranceles 10%
        double envio = 25.00; // Envío internacional
        double seguro = monto * 0.02; // Seguro 2%
        double total = monto + impuesto + aranceles + envio + seguro;

        System.out.printf("    Subtotal: $%.2f\n", monto);
        System.out.printf("    IVA (16%%): $%.2f\n", impuesto);
        System.out.printf("    Aranceles (10%%): $%.2f\n", aranceles);
        System.out.printf("    Envío internacional: $%.2f\n", envio);
        System.out.printf("    Seguro (2%%): $%.2f\n", seguro);
        System.out.printf("    ✓ Total: $%.2f\n", total);
    }

    @Override
    protected void prepararEnvio() {
        System.out.println("[4] Preparando envío INTERNACIONAL...");
        System.out.println("    - Empaquetando productos con protección adicional");
        System.out.println("    - Generando documentación aduanera");
        System.out.println("    - Declaración de valor y contenido");
        System.out.println("    - Courier asignado: FedEx/DHL International");
        System.out.println("    - Tiempo estimado: 7-15 días hábiles");
        System.out.println("    ✓ Envío preparado con documentación aduanera");
    }

    @Override
    protected void notificarCliente(String numeroPedido) {
        System.out.println("[5] Notificando al cliente (Internacional)...");
        System.out.println("    ✓ Email enviado con información de rastreo");
        System.out.println("    ✓ Instrucciones aduaneras incluidas");
        System.out.println("    ✓ Información de contacto de courier internacional");
    }

    // Sobrescribir hook method - pedidos internacionales requieren verificación adicional
    @Override
    protected boolean requiereVerificacionAdicional() {
        return true;
    }

    @Override
    protected void verificacionAdicional() {
        System.out.println("[3b] Verificación adicional para envío internacional...");
        System.out.println("    - Validando dirección internacional");
        System.out.println("    - Verificando restricciones de productos");
        System.out.println("    - Confirmando cobertura de courier");
        System.out.println("    ✓ Verificaciones internacionales completadas");
    }
}
