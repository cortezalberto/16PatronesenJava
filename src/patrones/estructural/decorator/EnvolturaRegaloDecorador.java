package patrones.estructural.decorator;

import patrones.creacional.factory.Producto;

/**
 * Patrón Decorator - Decorador concreto: Envoltura de Regalo
 */
public class EnvolturaRegaloDecorador extends ProductoDecorador {
    private static final double COSTO_ENVOLTURA = 3.50;

    public EnvolturaRegaloDecorador(Producto producto) {
        super(producto);
    }

    @Override
    public void mostrarInfo() {
        productoDecorado.mostrarInfo();
        System.out.println("  + Envoltura de regalo ($" + COSTO_ENVOLTURA + ")");
    }

    @Override
    public double getPrecio() {
        return productoDecorado.getPrecio() + COSTO_ENVOLTURA;
    }

    @Override
    public String getNombre() {
        return productoDecorado.getNombre() + " [Con envoltura de regalo]";
    }
}
