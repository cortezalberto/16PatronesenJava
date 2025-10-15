package patrones.comportamiento.state;

/**
 * Interfaz State para el patrón State
 * Define las operaciones que pueden realizarse en cualquier estado
 */
public interface EstadoPedido {
    void siguiente(PedidoContext pedido);
    void anterior(PedidoContext pedido);
    void cancelar(PedidoContext pedido);
    void mostrarEstado();
    String getNombreEstado();
}
