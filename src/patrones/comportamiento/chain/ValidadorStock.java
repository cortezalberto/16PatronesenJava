package patrones.comportamiento.chain;

import patrones.creacional.builder.Pedido;

/**
 * Patrón Chain of Responsibility - Validador de Stock
 */
public class ValidadorStock extends ValidadorPedido {

    @Override
    public boolean validar(Pedido pedido) {
        System.out.println("[OK] Validando disponibilidad de stock...");

        // Simulación: todos los productos tienen stock
        boolean stockDisponible = true;

        if (stockDisponible) {
            System.out.println("  Stock disponible para todos los productos");
            return validarSiguiente(pedido);
        } else {
            System.out.println("  [X] ERROR: Stock insuficiente");
            return false;
        }
    }
}
