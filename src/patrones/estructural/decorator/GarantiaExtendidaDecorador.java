package patrones.estructural.decorator;

import patrones.creacional.factory.Producto;

/**
 * Patrón Decorator - Decorador concreto: Garantía Extendida
 */
public class GarantiaExtendidaDecorador extends ProductoDecorador {
    private static final double COSTO_POR_MES = 2.50;
    private int mesesExtra;

    public GarantiaExtendidaDecorador(Producto producto, int mesesExtra) {
        super(producto);
        this.mesesExtra = mesesExtra;
    }

    @Override
    public void mostrarInfo() {
        productoDecorado.mostrarInfo();
        double costoTotal = mesesExtra * COSTO_POR_MES;
        System.out.printf("  + Garantía extendida +%d meses ($%.2f)\n", mesesExtra, costoTotal);
    }

    @Override
    public double getPrecio() {
        return productoDecorado.getPrecio() + (mesesExtra * COSTO_POR_MES);
    }

    @Override
    public String getNombre() {
        return productoDecorado.getNombre() + " [Garantía extendida +" + mesesExtra + " meses]";
    }
}
