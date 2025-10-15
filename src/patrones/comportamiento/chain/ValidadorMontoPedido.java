package patrones.comportamiento.chain;

import patrones.creacional.builder.Pedido;

/**
 * Patrón Chain of Responsibility - Validador de Monto del Pedido
 */
public class ValidadorMontoPedido extends ValidadorPedido {
    private static final double MONTO_MINIMO = 10.00;
    private static final double MONTO_MAXIMO = 5000.00;

    @Override
    public boolean validar(Pedido pedido) {
        System.out.println("[OK] Validando monto del pedido...");

        double total = pedido.calcularTotal();

        if (total < MONTO_MINIMO) {
            System.out.println("  [X] ERROR: El monto mínimo es $" + MONTO_MINIMO);
            return false;
        }

        if (total > MONTO_MAXIMO) {
            System.out.println("  [X] ERROR: El monto máximo es $" + MONTO_MAXIMO);
            return false;
        }

        System.out.printf("  Monto válido: $%.2f\n", total);
        return validarSiguiente(pedido);
    }
}
