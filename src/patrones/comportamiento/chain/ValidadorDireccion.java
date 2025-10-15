package patrones.comportamiento.chain;

import patrones.creacional.builder.Pedido;

/**
 * Patrón Chain of Responsibility - Validador de Dirección
 */
public class ValidadorDireccion extends ValidadorPedido {

    @Override
    public boolean validar(Pedido pedido) {
        System.out.println("[OK] Validando dirección de envío...");

        // Simulación: validar que la dirección no esté vacía
        // En un sistema real, se verificaría con una API de geocodificación
        boolean direccionValida = true;

        if (direccionValida) {
            System.out.println("  Dirección válida y verificada");
            return validarSiguiente(pedido);
        } else {
            System.out.println("  [X] ERROR: Dirección inválida");
            return false;
        }
    }
}
