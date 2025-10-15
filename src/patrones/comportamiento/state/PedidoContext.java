package patrones.comportamiento.state;

/**
 * Context para el patrón State
 * Mantiene una referencia al estado actual y delega operaciones al estado
 */
public class PedidoContext {
    private EstadoPedido estadoActual;
    private String numeroPedido;
    private double monto;

    public PedidoContext(String numeroPedido, double monto) {
        this.numeroPedido = numeroPedido;
        this.monto = monto;
        // Estado inicial: Nuevo
        this.estadoActual = new EstadoNuevo();
        System.out.println("📦 Pedido " + numeroPedido + " creado por $" + String.format("%.2f", monto));
    }

    public void setEstado(EstadoPedido estado) {
        this.estadoActual = estado;
    }

    public EstadoPedido getEstado() {
        return estadoActual;
    }

    public String getNumeroPedido() {
        return numeroPedido;
    }

    public double getMonto() {
        return monto;
    }

    // Delegar operaciones al estado actual
    public void avanzar() {
        estadoActual.siguiente(this);
    }

    public void retroceder() {
        estadoActual.anterior(this);
    }

    public void cancelar() {
        estadoActual.cancelar(this);
    }

    public void mostrarEstado() {
        System.out.print("Pedido " + numeroPedido + ": ");
        estadoActual.mostrarEstado();
    }
}
