package patrones.creacional.builder;

import patrones.creacional.factory.Producto;
import java.util.List;

/**
 * Patrón Builder - Producto complejo (Pedido)
 */
public class Pedido {
    private List<Producto> productos;
    private String direccionEnvio;
    private String metodoEnvio;
    private boolean esRegalo;
    private String mensajeRegalo;
    private boolean envolturaRegalo;
    private String notasEspeciales;

    private Pedido(PedidoBuilder builder) {
        this.productos = builder.productos;
        this.direccionEnvio = builder.direccionEnvio;
        this.metodoEnvio = builder.metodoEnvio;
        this.esRegalo = builder.esRegalo;
        this.mensajeRegalo = builder.mensajeRegalo;
        this.envolturaRegalo = builder.envolturaRegalo;
        this.notasEspeciales = builder.notasEspeciales;
    }

    public void mostrarResumen() {
        System.out.println("\n=== RESUMEN DEL PEDIDO ===");
        System.out.println("Productos:");
        for (Producto p : productos) {
            System.out.println("  - " + p.getNombre() + " ($" + p.getPrecio() + ")");
        }
        System.out.println("Dirección de envío: " + direccionEnvio);
        System.out.println("Método de envío: " + metodoEnvio);
        if (esRegalo) {
            System.out.println("Es un regalo: Sí");
            if (envolturaRegalo) {
                System.out.println("Con envoltura de regalo");
            }
            if (mensajeRegalo != null) {
                System.out.println("Mensaje: " + mensajeRegalo);
            }
        }
        if (notasEspeciales != null) {
            System.out.println("Notas especiales: " + notasEspeciales);
        }
        System.out.println("==========================");
    }

    public double calcularTotal() {
        double total = 0.0;
        for (Producto p : productos) {
            total += p.getPrecio();
        }
        if (metodoEnvio.equals("Express")) {
            total += 15.00;
        } else if (metodoEnvio.equals("Standard")) {
            total += 5.00;
        }
        if (envolturaRegalo) {
            total += 3.50;
        }
        return total;
    }

    // Getters
    public List<Producto> getProductos() { return productos; }
    public String getDireccionEnvio() { return direccionEnvio; }
    public String getMetodoEnvio() { return metodoEnvio; }
    public boolean isEsRegalo() { return esRegalo; }

    /**
     * Builder estático interno para construir objetos Pedido
     */
    public static class PedidoBuilder {
        private List<Producto> productos;
        private String direccionEnvio;
        private String metodoEnvio = "Standard"; // valor por defecto
        private boolean esRegalo = false;
        private String mensajeRegalo = null;
        private boolean envolturaRegalo = false;
        private String notasEspeciales = null;

        public PedidoBuilder(List<Producto> productos, String direccionEnvio) {
            this.productos = productos;
            this.direccionEnvio = direccionEnvio;
        }

        public PedidoBuilder conMetodoEnvio(String metodoEnvio) {
            this.metodoEnvio = metodoEnvio;
            return this;
        }

        public PedidoBuilder esRegaloFlag(boolean esRegalo) {
            this.esRegalo = esRegalo;
            return this;
        }

        public PedidoBuilder conMensajeRegalo(String mensaje) {
            this.mensajeRegalo = mensaje;
            this.esRegalo = true;
            return this;
        }

        public PedidoBuilder conEnvolturaRegalo(boolean envoltura) {
            this.envolturaRegalo = envoltura;
            if (envoltura) {
                this.esRegalo = true;
            }
            return this;
        }

        public PedidoBuilder conNotasEspeciales(String notas) {
            this.notasEspeciales = notas;
            return this;
        }

        public Pedido construir() {
            return new Pedido(this);
        }
    }
}
