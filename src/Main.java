import patrones.creacional.singleton.DatabaseConnection;
import patrones.creacional.factory.*;
import patrones.creacional.builder.Pedido;
import patrones.creacional.prototype.*;
import patrones.estructural.decorator.*;
import patrones.estructural.adapter.*;
import patrones.estructural.composite.*;
import patrones.estructural.facade.*;
import patrones.estructural.proxy.*;
import patrones.comportamiento.observer.*;
import patrones.comportamiento.strategy.*;
import patrones.comportamiento.chain.*;
import patrones.comportamiento.template.*;
import patrones.comportamiento.state.*;
import patrones.comportamiento.command.*;
import patrones.comportamiento.iterator.*;

import java.util.Arrays;
import java.util.List;

/**
 * Demostración completa de 16 patrones de diseño en Java
 * Contexto: Sistema de comercio electrónico
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=====================================================");
        System.out.println("DEMOSTRACIÓN DE 16 PATRONES DE DISEÑO EN JAVA");
        System.out.println("=====================================================\n");

        // ============================================
        // 1. PATRÓN SINGLETON - Conexión a BD
        // ============================================
        System.out.println(">>> 1. PATRÓN SINGLETON <<<");
        DatabaseConnection db1 = DatabaseConnection.getInstance();
        DatabaseConnection db2 = DatabaseConnection.getInstance();

        System.out.println("¿Son la misma instancia? " + (db1 == db2));
        db1.query("SELECT * FROM usuarios");
        System.out.println();

        // ============================================
        // 2. PATRÓN FACTORY - Crear productos
        // ============================================
        System.out.println(">>> 2. PATRÓN FACTORY <<<");
        Libro libro1 = ProductoFactory.crearLibro("Cien Años de Soledad", 25.99, "Gabriel García Márquez");
        Libro libro2 = ProductoFactory.crearLibro("Don Quijote", 19.99, "Miguel de Cervantes");
        Electronico laptop = ProductoFactory.crearElectronico("Laptop HP", 899.99, 24);
        Electronico telefono = ProductoFactory.crearElectronico("iPhone 15", 999.99, 12);

        libro1.mostrarInfo();
        libro2.mostrarInfo();
        laptop.mostrarInfo();
        telefono.mostrarInfo();
        System.out.println();

        // ============================================
        // 3. PATRÓN OBSERVER - Sistema de notificaciones
        // ============================================
        System.out.println(">>> 3. PATRÓN OBSERVER <<<");
        Tienda tienda = new Tienda("TechStore");

        Cliente cliente1 = new Cliente("Juan Pérez");
        Cliente cliente2 = new Cliente("María López");
        Cliente cliente3 = new Cliente("Carlos Gómez");

        tienda.suscribir(cliente1);
        tienda.suscribir(cliente2);
        tienda.suscribir(cliente3);

        tienda.nuevaOferta("50% descuento en laptops");

        System.out.println();
        tienda.desuscribir(cliente2);
        System.out.println();

        tienda.nuevaOferta("Black Friday: Todo al 70% de descuento");
        System.out.println();

        // ============================================
        // 4. PATRÓN STRATEGY - Diferentes formas de pago
        // ============================================
        System.out.println(">>> 4. PATRÓN STRATEGY <<<");

        // Carrito 1 - Pago con tarjeta
        CarritoCompra carrito1 = new CarritoCompra();
        carrito1.agregarProducto(libro1);
        carrito1.agregarProducto(laptop);
        carrito1.setEstrategiaPago(new PagoTarjeta("4532-1234-5678-9012"));
        carrito1.checkout();

        // Carrito 2 - Pago en efectivo
        CarritoCompra carrito2 = new CarritoCompra();
        carrito2.agregarProducto(telefono);
        carrito2.agregarProducto(libro2);
        carrito2.setEstrategiaPago(new PagoEfectivo());
        carrito2.checkout();

        // Carrito 3 - Pago con PayPal
        CarritoCompra carrito3 = new CarritoCompra();
        carrito3.agregarProducto(laptop);
        carrito3.agregarProducto(telefono);
        carrito3.setEstrategiaPago(new PagoPayPal("usuario@email.com"));
        carrito3.checkout();

        // ============================================
        // 5. PATRÓN DECORATOR - Agregar funcionalidades a productos
        // ============================================
        System.out.println(">>> 5. PATRÓN DECORATOR <<<");

        // Producto simple
        Electronico tablet = ProductoFactory.crearElectronico("iPad Pro", 799.99, 12);
        tablet.mostrarInfo();
        System.out.println("Precio base: $" + tablet.getPrecio() + "\n");

        // Producto con envoltura de regalo
        Producto tabletConEnvoltura = new EnvolturaRegaloDecorador(tablet);
        System.out.println("Con decorador de envoltura:");
        tabletConEnvoltura.mostrarInfo();
        System.out.println("Precio total: $" + tabletConEnvoltura.getPrecio() + "\n");

        // Producto con múltiples decoradores
        Electronico laptopPremium = ProductoFactory.crearElectronico("MacBook Pro", 1499.99, 12);
        Producto laptopConSeguro = new SeguroDecorador(laptopPremium);
        Producto laptopConGarantia = new GarantiaExtendidaDecorador(laptopConSeguro, 24);
        Producto laptopCompleta = new EnvolturaRegaloDecorador(laptopConGarantia);

        System.out.println("Producto con múltiples decoradores:");
        laptopCompleta.mostrarInfo();
        System.out.printf("Precio total: $%.2f\n", laptopCompleta.getPrecio());
        System.out.println();

        // ============================================
        // 6. PATRÓN BUILDER - Construir pedidos complejos
        // ============================================
        System.out.println(">>> 6. PATRÓN BUILDER <<<");

        // Pedido simple
        List<Producto> productos1 = Arrays.asList(libro1, tablet);
        Pedido pedido1 = new Pedido.PedidoBuilder(productos1, "Calle Principal 123, Madrid")
                .conMetodoEnvio("Standard")
                .construir();

        pedido1.mostrarResumen();
        System.out.printf("Total del pedido: $%.2f\n", pedido1.calcularTotal());
        System.out.println();

        // Pedido complejo con todas las opciones
        List<Producto> productos2 = Arrays.asList(laptop, telefono);
        Pedido pedido2 = new Pedido.PedidoBuilder(productos2, "Avenida Libertad 456, Barcelona")
                .conMetodoEnvio("Express")
                .esRegaloFlag(true)
                .conEnvolturaRegalo(true)
                .conMensajeRegalo("¡Feliz cumpleaños!")
                .conNotasEspeciales("Entregar por la mañana")
                .construir();

        pedido2.mostrarResumen();
        System.out.printf("Total del pedido: $%.2f\n", pedido2.calcularTotal());
        System.out.println();

        // ============================================
        // 7. PATRÓN CHAIN OF RESPONSIBILITY - Validar pedidos
        // ============================================
        System.out.println(">>> 7. PATRÓN CHAIN OF RESPONSIBILITY <<<");

        // Configurar la cadena de validadores
        ValidadorStock validadorStock = new ValidadorStock();
        ValidadorDireccion validadorDireccion = new ValidadorDireccion();
        ValidadorMontoPedido validadorMonto = new ValidadorMontoPedido();
        ValidadorMetodoPago validadorPago = new ValidadorMetodoPago();

        validadorStock.setSiguiente(validadorDireccion);
        validadorDireccion.setSiguiente(validadorMonto);
        validadorMonto.setSiguiente(validadorPago);

        System.out.println("\n=== VALIDANDO PEDIDO 1 ===");
        boolean pedido1Valido = validadorStock.validar(pedido1);
        if (pedido1Valido) {
            System.out.println("\n[OK][OK][OK] PEDIDO VALIDADO EXITOSAMENTE [OK][OK][OK]\n");
        } else {
            System.out.println("\n[X][X][X] PEDIDO RECHAZADO [X][X][X]\n");
        }

        System.out.println("=== VALIDANDO PEDIDO 2 ===");
        boolean pedido2Valido = validadorStock.validar(pedido2);
        if (pedido2Valido) {
            System.out.println("\n[OK][OK][OK] PEDIDO VALIDADO EXITOSAMENTE [OK][OK][OK]\n");
        } else {
            System.out.println("\n[X][X][X] PEDIDO RECHAZADO [X][X][X]\n");
        }

        // ============================================
        // 8. PATRÓN ADAPTER - Integrar sistemas de envío
        // ============================================
        System.out.println(">>> 8. PATRÓN ADAPTER <<<");

        double peso = 2.5; // kg
        String destino = "Madrid, España";

        // Usar DHL a través del adaptador
        System.out.println("\n--- Envío con DHL ---");
        SistemaDHL dhl = new SistemaDHL();
        ServicioEnvio servicioDHL = new AdaptadorDHL(dhl);
        servicioDHL.enviarPaquete(destino, peso);
        System.out.printf("Costo: $%.2f\n", servicioDHL.calcularCosto(destino, peso));
        System.out.println("Estado: " + servicioDHL.obtenerEstado());

        // Usar FedEx a través del adaptador
        System.out.println("\n--- Envío con FedEx ---");
        SistemaFedEx fedex = new SistemaFedEx();
        ServicioEnvio servicioFedEx = new AdaptadorFedEx(fedex);
        servicioFedEx.enviarPaquete(destino, peso);
        System.out.printf("Costo: $%.2f\n", servicioFedEx.calcularCosto(destino, peso));
        System.out.println("Estado: " + servicioFedEx.obtenerEstado());

        // Usar Correos a través del adaptador
        System.out.println("\n--- Envío con Correos ---");
        SistemaCorreos correos = new SistemaCorreos();
        ServicioEnvio servicioCorreos = new AdaptadorCorreos(correos);
        servicioCorreos.enviarPaquete(destino, peso);
        System.out.printf("Costo: $%.2f\n", servicioCorreos.calcularCosto(destino, peso));
        System.out.println("Estado: " + servicioCorreos.obtenerEstado());

        // ============================================
        // 9. PATRÓN PROTOTYPE - Clonar productos
        // ============================================
        System.out.println(">>> 9. PATRÓN PROTOTYPE <<<");

        RegistroPrototipos registro = RegistroPrototipos.getInstance();

        // Clonar y personalizar una laptop
        ProductoPrototype laptop1 = registro.obtenerPrototipo("laptop");
        laptop1.setNombre("Laptop Gaming");
        laptop1.setPrecio(1299.99);
        laptop1.agregarEspecificacion("RAM", "16GB");
        laptop1.agregarEspecificacion("GPU", "NVIDIA RTX 3060");

        System.out.println("\n--- Producto clonado y personalizado ---");
        laptop1.mostrarInfo();

        // Clonar otro producto del mismo prototipo
        ProductoPrototype laptop2 = registro.obtenerPrototipo("laptop");
        laptop2.setNombre("Laptop Oficina");
        laptop2.setPrecio(899.99);

        System.out.println("\n--- Otro producto del mismo prototipo ---");
        laptop2.mostrarInfo();

        // Demostrar que son instancias diferentes
        System.out.println("\n¿Son el mismo objeto? " + (laptop1 == laptop2));
        System.out.println();

        // ============================================
        // 10. PATRÓN COMPOSITE - Categorías y Paquetes
        // ============================================
        System.out.println(">>> 10. PATRÓN COMPOSITE <<<");

        // Crear categorías
        Categoria electronica = new Categoria("Electrónica");
        Categoria computadoras = new Categoria("Computadoras");
        Categoria accesorios = new Categoria("Accesorios");

        // Agregar productos a categorías
        computadoras.agregar(new ProductoItem("MacBook Pro", 1499.99, "Laptop profesional"));
        computadoras.agregar(new ProductoItem("Dell XPS", 1299.99, "Laptop ultraligera"));

        accesorios.agregar(new ProductoItem("Mouse Logitech", 29.99, "Mouse inalámbrico"));
        accesorios.agregar(new ProductoItem("Teclado Mecánico", 89.99, "RGB retroiluminado"));

        // Crear jerarquía
        electronica.agregar(computadoras);
        electronica.agregar(accesorios);

        System.out.println("\n--- Estructura del catálogo ---");
        electronica.mostrarDetalle(0);

        // Crear paquete con descuento
        PaqueteProductos paqueteGamer = new PaqueteProductos("Paquete Gamer", 15.0);
        paqueteGamer.agregar(new ProductoItem("Laptop Gaming", 1299.99, "Alto rendimiento"));
        paqueteGamer.agregar(new ProductoItem("Mouse Gaming", 59.99, "12000 DPI"));
        paqueteGamer.agregar(new ProductoItem("Auriculares", 79.99, "Sonido 7.1"));

        System.out.println("\n--- Paquete especial ---");
        paqueteGamer.mostrarDetalle(0);
        System.out.println();

        // ============================================
        // 11. PATRÓN TEMPLATE METHOD - Procesamiento de Pedidos
        // ============================================
        System.out.println(">>> 11. PATRÓN TEMPLATE METHOD <<<");

        // Procesar pedido nacional
        ProcesadorPedido procesadorNacional = new ProcesadorPedidoNacional();
        procesadorNacional.procesarPedido("ORD-001-NAC", 500.00);

        // Procesar pedido internacional
        ProcesadorPedido procesadorInternacional = new ProcesadorPedidoInternacional();
        procesadorInternacional.procesarPedido("ORD-002-INT", 750.00);

        // Procesar pedido express
        ProcesadorPedido procesadorExpress = new ProcesadorPedidoExpress();
        procesadorExpress.procesarPedido("ORD-003-EXP", 300.00);

        // ============================================
        // 12. PATRÓN STATE - Gestión de Estados de Pedido
        // ============================================
        System.out.println(">>> 12. PATRÓN STATE <<<");

        // Crear pedido y avanzar por los estados
        PedidoContext pedidoState = new PedidoContext("ORD-STATE-001", 899.99);

        System.out.println("\n--- Flujo normal del pedido ---");
        pedidoState.mostrarEstado();

        pedidoState.avanzar(); // Nuevo -> Confirmado
        pedidoState.mostrarEstado();

        pedidoState.avanzar(); // Confirmado -> Enviado
        pedidoState.mostrarEstado();

        pedidoState.avanzar(); // Enviado -> Entregado
        pedidoState.mostrarEstado();

        System.out.println("\n--- Intentar avanzar desde estado final ---");
        pedidoState.avanzar(); // Ya está entregado

        // Crear otro pedido y cancelarlo
        System.out.println("\n--- Flujo de cancelación ---");
        PedidoContext pedidoCancelado = new PedidoContext("ORD-STATE-002", 450.00);
        pedidoCancelado.mostrarEstado();

        pedidoCancelado.avanzar(); // Nuevo -> Confirmado
        pedidoCancelado.mostrarEstado();

        pedidoCancelado.cancelar(); // Cancelar desde Confirmado
        pedidoCancelado.mostrarEstado();

        System.out.println("\n--- Intentar operaciones en pedido cancelado ---");
        pedidoCancelado.avanzar();
        pedidoCancelado.cancelar();

        // ============================================
        // 13. PATRÓN FACADE - Simplificar compras
        // ============================================
        System.out.println(">>> 13. PATRÓN FACADE <<<");

        // Usar fachada para realizar compra completa
        TiendaFacade tiendaFacade = new TiendaFacade("MegaStore Online");

        System.out.println("\n--- Compra completa con Facade ---");
        PedidoContext pedidoFacade = tiendaFacade.realizarCompraCompleta(
            "electronico",
            "Samsung Galaxy S24",
            899.99,
            "Calle Mayor 789, Valencia",
            "4532-9876-5432-1098"
        );

        // Compra rápida
        tiendaFacade.compraRapida("AirPods Pro", 249.99, "Plaza España 10, Sevilla");

        // Consultar estado
        tiendaFacade.consultarEstadoPedido(pedidoFacade);

        // ============================================
        // 14. PATRÓN PROXY - Control de acceso a productos premium
        // ============================================
        System.out.println(">>> 14. PATRÓN PROXY <<<");

        System.out.println("\n--- Usuario no autenticado ---");
        ProductoPremiumProxy cursoOnline1 = new ProductoPremiumProxy(
            "Curso Avanzado de Java",
            199.99,
            "Videos HD + Material descargable",
            false, // No autenticado
            "basico"
        );

        cursoOnline1.mostrarDetalles();
        System.out.println();
        cursoOnline1.descargarContenidoDigital();

        System.out.println("\n--- Usuario autenticado con suscripción básica ---");
        ProductoPremiumProxy cursoOnline2 = new ProductoPremiumProxy(
            "Masterclass de Arquitectura de Software",
            299.99,
            "Videos 4K + Certificado + Mentoría",
            true, // Autenticado
            "basico"
        );

        cursoOnline2.mostrarDetalles();
        System.out.println();
        cursoOnline2.descargarContenidoDigital();

        System.out.println("\n--- Actualizar a suscripción premium ---");
        cursoOnline2.actualizarSuscripcion("premium");
        System.out.println();
        cursoOnline2.descargarContenidoDigital();
        System.out.println();

        // ============================================
        // 15. PATRÓN COMMAND - Sistema de descuentos
        // ============================================
        System.out.println(">>> 15. PATRÓN COMMAND <<<");

        // Crear carrito para comandos
        CarritoCompraCommand carritoCmd = new CarritoCompraCommand();
        carritoCmd.agregarProducto(laptop);
        carritoCmd.agregarProducto(telefono);
        carritoCmd.agregarProducto(tablet);

        System.out.println("\n--- Carrito inicial ---");
        carritoCmd.mostrarResumen();

        // Crear gestor de promociones
        GestorPromociones gestor = new GestorPromociones();

        // Aplicar descuento del 10%
        Command descuento10 = new AplicarDescuentoPorcentajeCommand(carritoCmd, 10, "Cliente frecuente");
        gestor.ejecutarComando(descuento10);
        carritoCmd.mostrarResumen();

        // Aplicar descuento adicional del 5%
        Command descuento5 = new AplicarDescuentoPorcentajeCommand(carritoCmd, 15, "Black Friday");
        gestor.ejecutarComando(descuento5);
        carritoCmd.mostrarResumen();

        // Deshacer último descuento
        System.out.println("--- Deshaciendo último descuento ---");
        gestor.deshacer();
        carritoCmd.mostrarResumen();

        // Aplicar descuento fijo
        Command descuentoFijo = new AplicarDescuentoFijoCommand(carritoCmd, 100, "Cupón especial");
        gestor.ejecutarComando(descuentoFijo);
        carritoCmd.mostrarResumen();

        // Mostrar historial
        gestor.mostrarHistorial();

        // Rehacer
        System.out.println("--- Rehaciendo descuento ---");
        gestor.rehacer();
        carritoCmd.mostrarResumen();

        // ============================================
        // 16. PATRÓN ITERATOR - Navegación de catálogo
        // ============================================
        System.out.println(">>> 16. PATRÓN ITERATOR <<<");

        // Crear catálogo con productos
        Catalogo catalogoTech = new Catalogo("Tecnología 2025");

        catalogoTech.agregarItem(new ItemCatalogo("MacBook Pro M3", 1999.99, "Laptops", true, 5));
        catalogoTech.agregarItem(new ItemCatalogo("Dell XPS 15", 1599.99, "Laptops", true, 4));
        catalogoTech.agregarItem(new ItemCatalogo("HP Pavilion", 899.99, "Laptops", false, 3));
        catalogoTech.agregarItem(new ItemCatalogo("iPhone 15 Pro", 1199.99, "Smartphones", true, 5));
        catalogoTech.agregarItem(new ItemCatalogo("Samsung S24 Ultra", 1099.99, "Smartphones", true, 5));
        catalogoTech.agregarItem(new ItemCatalogo("Google Pixel 8", 699.99, "Smartphones", true, 4));
        catalogoTech.agregarItem(new ItemCatalogo("iPad Pro", 899.99, "Tablets", true, 5));
        catalogoTech.agregarItem(new ItemCatalogo("Surface Pro", 799.99, "Tablets", false, 4));
        catalogoTech.agregarItem(new ItemCatalogo("Mouse MX Master", 99.99, "Accesorios", true, 5));
        catalogoTech.agregarItem(new ItemCatalogo("Teclado Mecánico", 149.99, "Accesorios", true, 4));

        // Mostrar catálogo completo
        catalogoTech.mostrarCatalogo();

        // Iterar por categoría - Laptops
        System.out.println("--- Filtrar por categoría: Laptops ---");
        Iterator<ItemCatalogo> iteradorLaptops = catalogoTech.crearIteratorPorCategoria("Laptops");
        while (iteradorLaptops.hasNext()) {
            ItemCatalogo item = iteradorLaptops.next();
            item.mostrarInfo();
        }
        System.out.println();

        // Iterar solo productos en stock
        System.out.println("--- Filtrar productos en stock ---");
        Iterator<ItemCatalogo> iteradorStock = catalogoTech.crearIteratorEnStock();
        int contador = 0;
        while (iteradorStock.hasNext()) {
            ItemCatalogo item = iteradorStock.next();
            item.mostrarInfo();
            contador++;
        }
        System.out.println("Total en stock: " + contador + "\n");

        // Iterar por rango de precio
        System.out.println("--- Filtrar por precio: $500 - $1000 ---");
        Iterator<ItemCatalogo> iteradorPrecio = catalogoTech.crearIteratorPorPrecio(500, 1000);
        while (iteradorPrecio.hasNext()) {
            ItemCatalogo item = iteradorPrecio.next();
            item.mostrarInfo();
        }
        System.out.println();

        // Iterar por popularidad
        System.out.println("--- Ordenar por popularidad (Top 5) ---");
        Iterator<ItemCatalogo> iteradorPopular = catalogoTech.crearIteratorPorPopularidad();
        int top = 0;
        while (iteradorPopular.hasNext() && top < 5) {
            ItemCatalogo item = iteradorPopular.next();
            System.out.print((top + 1) + ". ");
            item.mostrarInfo();
            top++;
        }
        System.out.println();

        System.out.println("\n=====================================================");
        System.out.println("FIN DE LA DEMOSTRACIÓN - 16 PATRONES IMPLEMENTADOS");
        System.out.println("=====================================================");
        System.out.println("\nPATRONES IMPLEMENTADOS:");
        System.out.println("Creacionales (4): Singleton, Factory, Builder, Prototype");
        System.out.println("Estructurales (5): Decorator, Adapter, Composite, Facade, Proxy");
        System.out.println("Comportamiento (7): Observer, Strategy, Chain, Template, State, Command, Iterator");
    }
}
