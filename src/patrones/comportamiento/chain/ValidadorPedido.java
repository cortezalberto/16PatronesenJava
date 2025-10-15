package patrones.comportamiento.chain;

import patrones.creacional.builder.Pedido;

/**
 * Patrón Chain of Responsibility - Handler abstracto
 */
public abstract class ValidadorPedido {
    protected ValidadorPedido siguiente;

    public void setSiguiente(ValidadorPedido siguiente) {
        this.siguiente = siguiente;
    }

    public abstract boolean validar(Pedido pedido);

    protected boolean validarSiguiente(Pedido pedido) {
        if (siguiente != null) {
            return siguiente.validar(pedido);
        }
        return true;
    }
}
