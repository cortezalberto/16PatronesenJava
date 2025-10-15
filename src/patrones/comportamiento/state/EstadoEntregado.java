package patrones.comportamiento.state;

/**
 * Estado concreto: Pedido Entregado
 * El pedido ha sido entregado exitosamente al cliente
 */
public class EstadoEntregado implements EstadoPedido {

    @Override
    public void siguiente(PedidoContext pedido) {
        System.out.println("⚠ El pedido ya ha sido entregado (estado final)");
    }

    @Override
    public void anterior(PedidoContext pedido) {
        System.out.println("↩ Procesando devolución del pedido...");
        pedido.setEstado(new EstadoEnviado());
    }

    @Override
    public void cancelar(PedidoContext pedido) {
        System.out.println("⚠ No se puede cancelar un pedido ya entregado");
        System.out.println("   Para devoluciones, use el proceso de retroceso");
    }

    @Override
    public void mostrarEstado() {
        System.out.println("📬 ENTREGADO - Pedido entregado exitosamente");
    }

    @Override
    public String getNombreEstado() {
        return "ENTREGADO";
    }
}
