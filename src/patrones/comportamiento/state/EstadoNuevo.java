package patrones.comportamiento.state;

/**
 * Estado concreto: Pedido Nuevo
 * Estado inicial cuando se crea un pedido
 */
public class EstadoNuevo implements EstadoPedido {

    @Override
    public void siguiente(PedidoContext pedido) {
        System.out.println("✓ Pedido confirmado y en proceso de pago");
        pedido.setEstado(new EstadoConfirmado());
    }

    @Override
    public void anterior(PedidoContext pedido) {
        System.out.println("⚠ El pedido ya está en el estado inicial");
    }

    @Override
    public void cancelar(PedidoContext pedido) {
        System.out.println("✓ Pedido cancelado desde estado Nuevo");
        pedido.setEstado(new EstadoCancelado());
    }

    @Override
    public void mostrarEstado() {
        System.out.println("🆕 NUEVO - Pedido recibido, pendiente de confirmación");
    }

    @Override
    public String getNombreEstado() {
        return "NUEVO";
    }
}
