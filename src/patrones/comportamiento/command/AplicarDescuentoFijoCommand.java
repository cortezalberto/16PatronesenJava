package patrones.comportamiento.command;

/**
 * ConcreteCommand - Comando para aplicar descuento de monto fijo
 */
public class AplicarDescuentoFijoCommand implements Command {
    private CarritoCompraCommand carrito;
    private double monto;
    private String razon;
    private double descuentoAnterior;

    public AplicarDescuentoFijoCommand(CarritoCompraCommand carrito, double monto, String razon) {
        this.carrito = carrito;
        this.monto = monto;
        this.razon = razon;
    }

    @Override
    public void ejecutar() {
        descuentoAnterior = carrito.getDescuentoAplicado();
        carrito.aplicarDescuentoFijo(monto, razon);
    }

    @Override
    public void deshacer() {
        if (descuentoAnterior > 0) {
            carrito.aplicarDescuentoPorcentaje(descuentoAnterior, "Restauración de descuento");
        } else {
            carrito.removerDescuento();
        }
        System.out.println("⟲ Comando deshecho: " + getDescripcion());
    }

    @Override
    public String getDescripcion() {
        return "Aplicar descuento fijo de $" + monto + " - " + razon;
    }
}
