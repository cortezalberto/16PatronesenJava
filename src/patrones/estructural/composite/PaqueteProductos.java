package patrones.estructural.composite;

import java.util.ArrayList;
import java.util.List;

/**
 * Composite especializado para paquetes/bundles de productos
 * Aplica descuento automático cuando se compran productos juntos
 */
public class PaqueteProductos extends ComponenteCatalogo {
    private List<ComponenteCatalogo> productos;
    private double porcentajeDescuento;

    public PaqueteProductos(String nombre, double porcentajeDescuento) {
        super(nombre, 0.0);
        this.productos = new ArrayList<>();
        this.porcentajeDescuento = porcentajeDescuento;
    }

    @Override
    public void agregar(ComponenteCatalogo componente) {
        productos.add(componente);
    }

    @Override
    public void remover(ComponenteCatalogo componente) {
        productos.remove(componente);
    }

    @Override
    public void mostrarDetalle(int nivel) {
        String indent = obtenerIndentacion(nivel);
        double precioOriginal = getPrecioSinDescuento();
        double precioConDescuento = getPrecioTotal();
        double ahorro = precioOriginal - precioConDescuento;

        System.out.println(indent + "[Paquete] " + nombre);
        System.out.printf("%s  Descuento: %.0f%% | Precio original: $%.2f | Precio final: $%.2f | Ahorro: $%.2f\n",
                         indent, porcentajeDescuento, precioOriginal, precioConDescuento, ahorro);
        System.out.println(indent + "  Incluye:");

        for (ComponenteCatalogo producto : productos) {
            producto.mostrarDetalle(nivel + 2);
        }
    }

    @Override
    public double getPrecioTotal() {
        double total = getPrecioSinDescuento();
        return total * (1 - porcentajeDescuento / 100.0);
    }

    private double getPrecioSinDescuento() {
        double total = 0.0;
        for (ComponenteCatalogo producto : productos) {
            total += producto.getPrecioTotal();
        }
        return total;
    }

    public double getPorcentajeDescuento() {
        return porcentajeDescuento;
    }
}
