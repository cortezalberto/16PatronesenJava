package patrones.estructural.proxy;

/**
 * RealSubject - El objeto real que contiene la lógica de negocio
 */
public class ProductoPremiumReal implements ProductoPremium {
    private String nombre;
    private double precio;
    private String contenidoDigital;

    public ProductoPremiumReal(String nombre, double precio, String contenidoDigital) {
        this.nombre = nombre;
        this.precio = precio;
        this.contenidoDigital = contenidoDigital;
        // Simular carga costosa del producto
        cargarProducto();
    }

    private void cargarProducto() {
        System.out.println("⏳ Cargando producto premium: " + nombre + "...");
        try {
            Thread.sleep(500); // Simular tiempo de carga
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("✓ Producto premium cargado");
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("🌟 PRODUCTO PREMIUM 🌟");
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Contenido digital incluido: " + contenidoDigital);
    }

    @Override
    public double getPrecio() {
        return precio;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public void descargarContenidoDigital() {
        System.out.println("📥 Descargando: " + contenidoDigital);
        System.out.println("✓ Descarga completada");
    }
}
