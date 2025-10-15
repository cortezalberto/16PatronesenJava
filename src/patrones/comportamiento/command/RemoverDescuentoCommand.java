package patrones.comportamiento.command;

/**
 * ConcreteCommand - Comando para remover descuentos
 */
public class RemoverDescuentoCommand implements Command {
    private CarritoCompraCommand carrito;
    private double descuentoAnterior;

    public RemoverDescuentoCommand(CarritoCompraCommand carrito) {
        this.carrito = carrito;
    }

    @Override
    public void ejecutar() {
        descuentoAnterior = carrito.getDescuentoAplicado();
        carrito.removerDescuento();
    }

    @Override
    public void deshacer() {
        if (descuentoAnterior > 0) {
            carrito.aplicarDescuentoPorcentaje(descuentoAnterior, "Restauración de descuento");
            System.out.println("⟲ Comando deshecho: " + getDescripcion());
        }
    }

    @Override
    public String getDescripcion() {
        return "Remover descuento aplicado";
    }
}
