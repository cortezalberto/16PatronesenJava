package patrones.comportamiento.command;

import patrones.creacional.factory.Producto;
import java.util.ArrayList;
import java.util.List;

/**
 * Receiver - El objeto que sabe cómo realizar las operaciones
 */
public class CarritoCompraCommand {
    private List<Producto> productos;
    private double descuentoAplicado;
    private double totalOriginal;
    private double totalConDescuento;

    public CarritoCompraCommand() {
        this.productos = new ArrayList<>();
        this.descuentoAplicado = 0.0;
        this.totalOriginal = 0.0;
        this.totalConDescuento = 0.0;
    }

    public void agregarProducto(Producto producto) {
        productos.add(producto);
        calcularTotales();
    }

    public void aplicarDescuentoPorcentaje(double porcentaje, String razon) {
        this.descuentoAplicado = porcentaje;
        calcularTotales();
        System.out.println("✓ Descuento del " + porcentaje + "% aplicado (" + razon + ")");
    }

    public void aplicarDescuentoFijo(double monto, String razon) {
        double porcentaje = (monto / totalOriginal) * 100;
        this.descuentoAplicado = porcentaje;
        calcularTotales();
        System.out.println("✓ Descuento de $" + monto + " aplicado (" + razon + ")");
    }

    public void removerDescuento() {
        this.descuentoAplicado = 0.0;
        calcularTotales();
        System.out.println("✓ Descuento removido");
    }

    private void calcularTotales() {
        totalOriginal = 0.0;
        for (Producto p : productos) {
            totalOriginal += p.getPrecio();
        }
        totalConDescuento = totalOriginal * (1 - descuentoAplicado / 100);
    }

    public void mostrarResumen() {
        System.out.println("\n--- RESUMEN DEL CARRITO ---");
        System.out.println("Productos en carrito: " + productos.size());
        System.out.println("Total original: $" + String.format("%.2f", totalOriginal));
        if (descuentoAplicado > 0) {
            System.out.println("Descuento aplicado: " + String.format("%.1f", descuentoAplicado) + "%");
            System.out.println("Ahorro: $" + String.format("%.2f", totalOriginal - totalConDescuento));
        }
        System.out.println("TOTAL A PAGAR: $" + String.format("%.2f", totalConDescuento));
        System.out.println("---------------------------\n");
    }

    public double getTotalOriginal() {
        return totalOriginal;
    }

    public double getTotalConDescuento() {
        return totalConDescuento;
    }

    public double getDescuentoAplicado() {
        return descuentoAplicado;
    }

    public List<Producto> getProductos() {
        return new ArrayList<>(productos);
    }
}
