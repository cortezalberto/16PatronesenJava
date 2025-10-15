package patrones.comportamiento.template;

/**
 * Clase abstracta que define el Template Method
 * Define el esqueleto del algoritmo de procesamiento de pedidos
 */
public abstract class ProcesadorPedido {

    /**
     * Template Method - Define el flujo de procesamiento de pedidos
     * Este método no debe ser sobrescrito por subclases
     */
    public final void procesarPedido(String numeroPedido, double monto) {
        System.out.println("\n=== PROCESANDO PEDIDO " + numeroPedido + " ===");

        verificarInventario();
        calcularCostos(monto);
        procesarPago(monto);

        if (requiereVerificacionAdicional()) {
            verificacionAdicional();
        }

        prepararEnvio();
        notificarCliente(numeroPedido);
        registrarOperacion(numeroPedido, monto);

        System.out.println("=== PEDIDO " + numeroPedido + " COMPLETADO ===\n");
    }

    // Pasos obligatorios (abstract) - deben ser implementados por subclases
    protected abstract void calcularCostos(double monto);
    protected abstract void prepararEnvio();
    protected abstract void notificarCliente(String numeroPedido);

    // Pasos con implementación por defecto - pueden ser sobrescritos
    protected void verificarInventario() {
        System.out.println("[1] Verificando inventario disponible...");
        System.out.println("    ✓ Inventario verificado");
    }

    protected void procesarPago(double monto) {
        System.out.printf("[2] Procesando pago de $%.2f...\n", monto);
        System.out.println("    ✓ Pago procesado exitosamente");
    }

    protected void registrarOperacion(String numeroPedido, double monto) {
        System.out.printf("[6] Registrando operación en base de datos...\n");
        System.out.println("    ✓ Pedido " + numeroPedido + " registrado");
    }

    // Hook method - puede ser sobrescrito opcionalmente
    protected boolean requiereVerificacionAdicional() {
        return false;
    }

    protected void verificacionAdicional() {
        System.out.println("[3b] Realizando verificación adicional...");
    }
}
