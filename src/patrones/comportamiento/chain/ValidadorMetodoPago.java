package patrones.comportamiento.chain;

import patrones.creacional.builder.Pedido;

/**
 * Patrón Chain of Responsibility - Validador de Método de Pago
 */
public class ValidadorMetodoPago extends ValidadorPedido {

    @Override
    public boolean validar(Pedido pedido) {
        System.out.println("[OK] Validando método de pago...");

        // Simulación: verificar que el método de pago esté activo
        boolean metodoValido = true;

        if (metodoValido) {
            System.out.println("  Método de pago verificado y autorizado");
            return validarSiguiente(pedido);
        } else {
            System.out.println("  [X] ERROR: Método de pago no autorizado");
            return false;
        }
    }
}
