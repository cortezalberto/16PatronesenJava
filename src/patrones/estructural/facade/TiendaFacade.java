package patrones.estructural.facade;

import patrones.creacional.factory.*;
import patrones.creacional.builder.*;
import patrones.comportamiento.chain.*;
import patrones.comportamiento.strategy.*;
import patrones.comportamiento.state.*;
import java.util.List;
import java.util.ArrayList;

/**
 * Patrón Facade - Proporciona una interfaz simplificada para realizar
 * operaciones complejas de la tienda que involucran múltiples subsistemas
 */
public class TiendaFacade {
    private String nombreTienda;

    public TiendaFacade(String nombreTienda) {
        this.nombreTienda = nombreTienda;
    }

    /**
     * Método de fachada que simplifica todo el proceso de compra:
     * 1. Crea productos
     * 2. Crea pedido
     * 3. Valida pedido
     * 4. Procesa pago
     * 5. Gestiona estado del pedido
     */
    public PedidoContext realizarCompraCompleta(
            String tipoProducto,
            String nombreProducto,
            double precio,
            String direccion,
            String numeroTarjeta) {

        System.out.println("\n=== PROCESANDO COMPRA EN " + nombreTienda + " ===");

        // 1. Crear producto usando Factory
        System.out.println("[1/5] Creando producto...");
        Producto producto;
        if (tipoProducto.equals("libro")) {
            producto = ProductoFactory.crearLibro(nombreProducto, precio, "Autor Desconocido");
        } else {
            producto = ProductoFactory.crearElectronico(nombreProducto, precio, 12);
        }
        System.out.println("✓ Producto creado: " + nombreProducto);

        // 2. Crear pedido usando Builder
        System.out.println("[2/5] Creando pedido...");
        List<Producto> productos = new ArrayList<>();
        productos.add(producto);

        Pedido pedido = new Pedido.PedidoBuilder(productos, direccion)
            .conMetodoEnvio("Express")
            .esRegaloFlag(false)
            .conNotasEspeciales("Pedido desde facade")
            .construir();
        System.out.println("✓ Pedido creado con dirección: " + direccion);

        // 3. Validar pedido usando Chain of Responsibility
        System.out.println("[3/5] Validando pedido...");
        ValidadorPedido validadorStock = new ValidadorStock();
        ValidadorPedido validadorDireccion = new ValidadorDireccion();
        ValidadorPedido validadorMonto = new ValidadorMontoPedido();
        ValidadorPedido validadorPago = new ValidadorMetodoPago();

        validadorStock.setSiguiente(validadorDireccion);
        validadorDireccion.setSiguiente(validadorMonto);
        validadorMonto.setSiguiente(validadorPago);

        boolean esValido = validadorStock.validar(pedido);
        if (!esValido) {
            System.out.println("✗ Pedido rechazado - validación fallida");
            return null;
        }
        System.out.println("✓ Pedido validado exitosamente");

        // 4. Procesar pago usando Strategy
        System.out.println("[4/5] Procesando pago...");
        CarritoCompra carrito = new CarritoCompra();
        carrito.agregarProducto(producto);
        carrito.setEstrategiaPago(new PagoTarjeta(numeroTarjeta));
        carrito.checkout();
        System.out.println("✓ Pago procesado");

        // 5. Crear contexto de seguimiento usando State
        System.out.println("[5/5] Generando orden de seguimiento...");
        PedidoContext pedidoContext = new PedidoContext("FAC-" + System.currentTimeMillis(), precio);
        pedidoContext.mostrarEstado();
        System.out.println("✓ Orden generada");

        System.out.println("\n¡COMPRA COMPLETADA EXITOSAMENTE EN " + nombreTienda + "!\n");

        return pedidoContext;
    }

    /**
     * Método de fachada simplificado para compras rápidas
     */
    public void compraRapida(String nombreProducto, double precio, String direccion) {
        System.out.println("\n=== COMPRA RÁPIDA EN " + nombreTienda + " ===");
        System.out.println("Producto: " + nombreProducto);
        System.out.println("Precio: $" + precio);
        System.out.println("Envío a: " + direccion);
        System.out.println("✓ Compra procesada con configuración por defecto");
        System.out.println("✓ Se enviará confirmación por email\n");
    }

    /**
     * Método de fachada para consultar estado de pedido
     */
    public void consultarEstadoPedido(PedidoContext pedido) {
        System.out.println("\n=== CONSULTA DE ESTADO - " + nombreTienda + " ===");
        if (pedido != null) {
            pedido.mostrarEstado();
        } else {
            System.out.println("✗ Pedido no encontrado");
        }
        System.out.println();
    }

    public String getNombreTienda() {
        return nombreTienda;
    }
}
