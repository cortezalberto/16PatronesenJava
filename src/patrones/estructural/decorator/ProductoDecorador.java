package patrones.estructural.decorator;

import patrones.creacional.factory.Producto;

/**
 * Patrón Decorator - Decorador base abstracto para productos
 */
public abstract class ProductoDecorador extends Producto {
    protected Producto productoDecorado;

    public ProductoDecorador(Producto producto) {
        super(producto.getNombre(), producto.getPrecio());
        this.productoDecorado = producto;
    }

    @Override
    public abstract void mostrarInfo();

    @Override
    public double getPrecio() {
        return productoDecorado.getPrecio();
    }

    @Override
    public String getNombre() {
        return productoDecorado.getNombre();
    }
}
