package patrones.comportamiento.command;

/**
 * ConcreteCommand - Comando para aplicar descuento por porcentaje
 */
public class AplicarDescuentoPorcentajeCommand implements Command {
    private CarritoCompraCommand carrito;
    private double porcentaje;
    private String razon;
    private double descuentoAnterior;

    public AplicarDescuentoPorcentajeCommand(CarritoCompraCommand carrito, double porcentaje, String razon) {
        this.carrito = carrito;
        this.porcentaje = porcentaje;
        this.razon = razon;
    }

    @Override
    public void ejecutar() {
        descuentoAnterior = carrito.getDescuentoAplicado();
        carrito.aplicarDescuentoPorcentaje(porcentaje, razon);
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
        return "Aplicar descuento del " + porcentaje + "% - " + razon;
    }
}
