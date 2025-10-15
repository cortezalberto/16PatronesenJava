package patrones.creacional.factory;

/**
 * Producto concreto - Electrónico
 */
public class Electronico extends Producto {
    private int garantiaMeses;

    public Electronico(String nombre, double precio, int garantiaMeses) {
        super(nombre, precio);
        this.garantiaMeses = garantiaMeses;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Electrónico: " + nombre + " | Garantía: " + garantiaMeses + " meses | Precio: $" + precio);
    }

    public int getGarantiaMeses() {
        return garantiaMeses;
    }
}
