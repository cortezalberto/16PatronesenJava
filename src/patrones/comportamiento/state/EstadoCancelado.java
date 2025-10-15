package patrones.comportamiento.state;

/**
 * Estado concreto: Pedido Cancelado
 * El pedido ha sido cancelado por el cliente o el sistema
 */
public class EstadoCancelado implements EstadoPedido {

    @Override
    public void siguiente(PedidoContext pedido) {
        System.out.println("⚠ No se puede avanzar un pedido cancelado");
    }

    @Override
    public void anterior(PedidoContext pedido) {
        System.out.println("⚠ No se puede retroceder un pedido cancelado");
    }

    @Override
    public void cancelar(PedidoContext pedido) {
        System.out.println("⚠ El pedido ya está cancelado");
    }

    @Override
    public void mostrarEstado() {
        System.out.println("❌ CANCELADO - Pedido cancelado (estado final)");
    }

    @Override
    public String getNombreEstado() {
        return "CANCELADO";
    }
}
