package patrones.comportamiento.state;

/**
 * Estado concreto: Pedido Enviado
 * El pedido ha salido del almacén y está en tránsito
 */
public class EstadoEnviado implements EstadoPedido {

    @Override
    public void siguiente(PedidoContext pedido) {
        System.out.println("✓ Pedido entregado al cliente");
        pedido.setEstado(new EstadoEntregado());
    }

    @Override
    public void anterior(PedidoContext pedido) {
        System.out.println("↩ Pedido devuelto a almacén (estado Confirmado)");
        pedido.setEstado(new EstadoConfirmado());
    }

    @Override
    public void cancelar(PedidoContext pedido) {
        System.out.println("⚠ No se puede cancelar un pedido en tránsito");
        System.out.println("   Por favor contacte al servicio de atención al cliente");
    }

    @Override
    public void mostrarEstado() {
        System.out.println("🚚 ENVIADO - En tránsito hacia el destino");
    }

    @Override
    public String getNombreEstado() {
        return "ENVIADO";
    }
}
