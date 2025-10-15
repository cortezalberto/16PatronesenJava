package patrones.comportamiento.state;

/**
 * Estado concreto: Pedido Confirmado
 * El pedido ha sido confirmado y el pago procesado
 */
public class EstadoConfirmado implements EstadoPedido {

    @Override
    public void siguiente(PedidoContext pedido) {
        System.out.println("✓ Pedido enviado al almacén para preparación");
        pedido.setEstado(new EstadoEnviado());
    }

    @Override
    public void anterior(PedidoContext pedido) {
        System.out.println("↩ Pedido devuelto a estado Nuevo");
        pedido.setEstado(new EstadoNuevo());
    }

    @Override
    public void cancelar(PedidoContext pedido) {
        System.out.println("✓ Pedido cancelado. Procesando reembolso...");
        pedido.setEstado(new EstadoCancelado());
    }

    @Override
    public void mostrarEstado() {
        System.out.println("✅ CONFIRMADO - Pago procesado, preparando para envío");
    }

    @Override
    public String getNombreEstado() {
        return "CONFIRMADO";
    }
}
