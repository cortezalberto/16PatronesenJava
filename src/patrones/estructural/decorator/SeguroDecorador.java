package patrones.estructural.decorator;

import patrones.creacional.factory.Producto;

/**
 * Patrón Decorator - Decorador concreto: Seguro
 */
public class SeguroDecorador extends ProductoDecorador {
    private static final double PORCENTAJE_SEGURO = 0.10; // 10% del precio base

    public SeguroDecorador(Producto producto) {
        super(producto);
    }

    @Override
    public void mostrarInfo() {
        productoDecorado.mostrarInfo();
        double costoSeguro = productoDecorado.getPrecio() * PORCENTAJE_SEGURO;
        System.out.printf("  + Seguro contra daños ($%.2f)\n", costoSeguro);
    }

    @Override
    public double getPrecio() {
        return productoDecorado.getPrecio() * (1 + PORCENTAJE_SEGURO);
    }

    @Override
    public String getNombre() {
        return productoDecorado.getNombre() + " [Con seguro]";
    }
}
