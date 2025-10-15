# Patrones de Diseño en Java

Este es un proyecto educacional que demuestra **16 patrones de diseño Gang of Four** en Java en un contexto de comercio electrónico.

## Patrones Implementados

### Patrones Creacionales (4):
1. **Singleton**: DatabaseConnection - instancia única de conexión a base de datos
2. **Factory**: ProductoFactory - crea productos Libro y Electronico
3. **Builder**: PedidoBuilder - construye pedidos complejos con múltiples opciones
4. **Prototype**: ProductoPrototype + RegistroPrototipos - clona productos para crear variantes

### Patrones Estructurales (5):
5. **Decorator**: ProductoDecorador - agrega funcionalidades a productos (envoltura de regalo, seguro, garantía extendida)
6. **Adapter**: Adaptadores de envío - integra DHL, FedEx y Correos con interfaz unificada
7. **Composite**: ComponenteCatalogo - maneja jerarquías de categorías y paquetes de productos
8. **Facade**: TiendaFacade - simplifica operaciones de compra coordinando múltiples subsistemas
9. **Proxy**: ProductoPremiumProxy - controla acceso a productos premium con lazy loading y autenticación

### Patrones de Comportamiento (7):
10. **Observer**: Tienda/Cliente - notifica clientes suscritos de nuevas ofertas
11. **Strategy**: EstrategiaPago - diferentes métodos de pago (tarjeta, efectivo, PayPal)
12. **Chain of Responsibility**: ValidadorPedido - valida pedidos a través de verificaciones secuenciales
13. **Template Method**: ProcesadorPedido - define flujo de procesamiento con pasos personalizables
14. **State**: EstadoPedido - gestiona transiciones de estados del pedido
15. **Command**: GestorPromociones - encapsula operaciones de descuento con undo/redo
16. **Iterator**: Catalogo - proporciona múltiples formas de recorrer productos con filtros

## Estructura del Proyecto

```
patronesJava8-main/
├── src/
│   ├── Main.java                                    # Punto de entrada
│   └── patrones/
│       ├── creacional/                              # Patrones Creacionales
│       │   ├── singleton/
│       │   │   └── DatabaseConnection.java
│       │   ├── factory/
│       │   │   ├── Producto.java                    # Clase base abstracta
│       │   │   ├── Libro.java
│       │   │   ├── Electronico.java
│       │   │   └── ProductoFactory.java
│       │   └── builder/
│       │       └── Pedido.java                      # Contiene clase PedidoBuilder estática
│       ├── estructural/                             # Patrones Estructurales
│       │   ├── decorator/
│       │   │   ├── ProductoDecorador.java           # Decorador base abstracto
│       │   │   ├── EnvolturaRegaloDecorador.java
│       │   │   ├── SeguroDecorador.java
│       │   │   └── GarantiaExtendidaDecorador.java
│       │   └── adapter/
│       │       ├── ServicioEnvio.java               # Interfaz Target
│       │       ├── SistemaDHL.java                  # Adaptee
│       │       ├── SistemaFedEx.java                # Adaptee
│       │       ├── SistemaCorreos.java              # Adaptee
│       │       ├── AdaptadorDHL.java
│       │       ├── AdaptadorFedEx.java
│       │       └── AdaptadorCorreos.java
│       └── comportamiento/                          # Patrones de Comportamiento
│           ├── observer/
│           │   ├── Observer.java                    # Interfaz
│           │   ├── Cliente.java
│           │   └── Tienda.java
│           ├── strategy/
│           │   ├── EstrategiaPago.java              # Interfaz
│           │   ├── CarritoCompra.java
│           │   ├── PagoTarjeta.java
│           │   ├── PagoEfectivo.java
│           │   └── PagoPayPal.java
│           └── chain/
│               ├── ValidadorPedido.java             # Clase abstracta
│               ├── ValidadorStock.java
│               ├── ValidadorDireccion.java
│               ├── ValidadorMontoPedido.java
│               └── ValidadorMetodoPago.java
├── README_JAVA.md                                   # Esta documentación
├── README.md                                        # Documentación principal
└── CLAUDE.md                                        # Guía para Claude Code
```

**Total:** 68 archivos Java organizados en 16 paquetes por tipo de patrón

## Requisitos

- **Java JDK 8 o superior**
- No requiere dependencias externas (usa solo la biblioteca estándar de Java)

## Compilación y Ejecución

### Compilar el proyecto

Desde el directorio raíz del proyecto:

```bash
cd src
find . -name "*.java" > sources.txt
javac -encoding UTF-8 @sources.txt
```

O en Windows PowerShell:

```powershell
cd src
Get-ChildItem -Recurse -Filter *.java | Select-Object -ExpandProperty FullName | Out-File -Encoding utf8 sources.txt
javac -encoding UTF-8 @sources.txt
```

### Ejecutar la demostración

```bash
cd src
java Main
```

### Salida esperada

El programa mostrará:

```
=====================================================
DEMOSTRACIÓN DE 16 PATRONES DE DISEÑO EN JAVA
=====================================================

>>> 1. PATRÓN SINGLETON <<<
...
>>> 2. PATRÓN FACTORY <<<
...
>>> 3. PATRÓN OBSERVER <<<
...
>>> 4. PATRÓN STRATEGY <<<
...
>>> 5. PATRÓN DECORATOR <<<
...
>>> 6. PATRÓN BUILDER <<<
...
>>> 7. PATRÓN CHAIN OF RESPONSIBILITY <<<
...
>>> 8. PATRÓN ADAPTER <<<
...
>>> 9. PATRÓN PROTOTYPE <<<
...
>>> 10. PATRÓN COMPOSITE <<<
...
>>> 11. PATRÓN TEMPLATE METHOD <<<
...
>>> 12. PATRÓN STATE <<<
...
>>> 13. PATRÓN FACADE <<<
...
>>> 14. PATRÓN PROXY <<<
...
>>> 15. PATRÓN COMMAND <<<
...
>>> 16. PATRÓN ITERATOR <<<
...
=====================================================
FIN DE LA DEMOSTRACIÓN - 16 PATRONES IMPLEMENTADOS
CREACIONALES: 4 | ESTRUCTURALES: 5 | COMPORTAMIENTO: 7
=====================================================
```

## Características de la Implementación Java

### Tipos de Clases

- **Clases abstractas**: `Producto`, `ProductoDecorador`, `ValidadorPedido`
- **Interfaces**: `ServicioEnvio`, `Observer`, `EstrategiaPago`
- **Clases concretas**: Implementaciones específicas de cada patrón
- **Clase interna estática**: `PedidoBuilder` dentro de `Pedido`

### Convenciones de Código

- **Nombres de clases**: PascalCase (e.g., `DatabaseConnection`)
- **Nombres de métodos**: camelCase (e.g., `mostrarInfo()`)
- **Nombres de paquetes**: lowercase (e.g., `patrones.creacional.singleton`)
- **Constantes**: UPPER_SNAKE_CASE (e.g., `MONTO_MINIMO`)

### Encapsulación

- Constructores privados para Singleton
- Campos `protected` en clases abstractas
- Campos `private` con getters/setters cuando es necesario
- Métodos `public` para API externa, `protected` para uso interno

## Demostración en Main.java

El archivo `Main.java` ejecuta una demostración completa de los 16 patrones:

1. **Singleton**: Crea dos referencias y verifica que son la misma instancia
2. **Factory**: Crea 2 libros y 2 electrónicos usando ProductoFactory
3. **Observer**: Crea tienda, suscribe 3 clientes, publica ofertas, demuestra desuscripción
4. **Strategy**: 3 carritos con diferentes estrategias de pago (tarjeta, efectivo con descuento 5%, PayPal)
5. **Decorator**: Producto simple, producto con envoltura, producto con múltiples decoradores
6. **Builder**: Pedido simple y pedido complejo con todas las opciones
7. **Chain of Responsibility**: Configura cadena de validadores (Stock → Dirección → Monto → Pago) y valida 2 pedidos
8. **Adapter**: Envía paquetes con DHL, FedEx y Correos usando interfaz unificada
9. **Prototype**: Clona productos desde registro y personaliza variantes independientes
10. **Composite**: Crea jerarquías de categorías y paquetes con descuento automático
11. **Template Method**: Procesa pedidos nacionales, internacionales y express con flujo consistente
12. **State**: Demuestra transiciones de estado del pedido (normal y cancelación)
13. **Facade**: Simplifica procesos de compra completos coordinando múltiples subsistemas
14. **Proxy**: Controla acceso a productos premium con lazy loading y verificación de suscripción
15. **Command**: Gestiona promociones con historial de comandos y funcionalidad undo/redo
16. **Iterator**: Recorre catálogo con 5 diferentes estrategias de iteración y filtros

## Arquitectura de Patrones

### 1. Singleton (DatabaseConnection)

```java
public class DatabaseConnection {
    private static DatabaseConnection instance;
    private String connectionString;

    private DatabaseConnection() {
        this.connectionString = "mysql://localhost:3306/midb";
    }

    public static synchronized DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }
}
```

**Características**:
- Constructor privado
- Método `getInstance()` sincronizado para thread-safety
- Variable estática que mantiene la única instancia

### 2. Factory (ProductoFactory)

```java
public class ProductoFactory {
    public static Libro crearLibro(String nombre, double precio, String autor) {
        return new Libro(nombre, precio, autor);
    }

    public static Electronico crearElectronico(String nombre, double precio, int garantiaMeses) {
        return new Electronico(nombre, precio, garantiaMeses);
    }
}
```

**Características**:
- Métodos estáticos para crear productos
- Encapsula la lógica de creación
- Jerarquía: `Producto` (abstracta) → `Libro`, `Electronico`

### 3. Builder (Pedido + PedidoBuilder)

```java
public class Pedido {
    // Constructor privado
    private Pedido(PedidoBuilder builder) { ... }

    public static class PedidoBuilder {
        public PedidoBuilder(List<Producto> productos, String direccionEnvio) { ... }

        public PedidoBuilder conMetodoEnvio(String metodoEnvio) {
            this.metodoEnvio = metodoEnvio;
            return this; // Fluent interface
        }

        public Pedido construir() {
            return new Pedido(this);
        }
    }
}
```

**Características**:
- Clase interna estática `PedidoBuilder`
- Fluent interface (métodos retornan `this`)
- Constructor privado en `Pedido`

### 4. Decorator (ProductoDecorador)

```java
public abstract class ProductoDecorador extends Producto {
    protected Producto productoDecorado;

    public ProductoDecorador(Producto producto) {
        super(producto.getNombre(), producto.getPrecio());
        this.productoDecorado = producto;
    }
}
```

**Características**:
- Hereda de `Producto` y contiene una referencia a `Producto`
- Decoradores concretos: `EnvolturaRegaloDecorador`, `SeguroDecorador`, `GarantiaExtendidaDecorador`
- Los decoradores son apilables

### 5. Adapter (ServicioEnvio)

```java
public interface ServicioEnvio {
    void enviarPaquete(String direccion, double peso);
    double calcularCosto(String direccion, double peso);
    String obtenerEstado();
}

public class AdaptadorFedEx implements ServicioEnvio {
    private SistemaFedEx sistemaFedEx;
    private static final double KG_TO_LBS = 2.20462;

    public void enviarPaquete(String direccion, double peso) {
        double pesoLibras = peso * KG_TO_LBS;
        sistemaFedEx.sendShipment(direccion, pesoLibras);
    }
}
```

**Características**:
- Interfaz `ServicioEnvio` define API unificada
- Adaptadores convierten unidades (kg ↔ lbs ↔ gramos)
- Sistemas externos: DHL (kg), FedEx (lbs), Correos (gramos)

### 6. Observer (Tienda + Cliente)

```java
public interface Observer {
    void actualizar(String mensaje);
}

public class Tienda {
    private List<Observer> clientes = new ArrayList<>();

    public void suscribir(Observer cliente) { clientes.add(cliente); }
    public void desuscribir(Observer cliente) { clientes.remove(cliente); }
    public void notificarClientes(String mensaje) {
        for (Observer cliente : clientes) {
            cliente.actualizar(mensaje);
        }
    }
}
```

**Características**:
- Interfaz `Observer` con método `actualizar()`
- `Tienda` mantiene lista de observadores
- Notificación sincrónica a todos los suscritos

### 7. Strategy (EstrategiaPago + CarritoCompra)

```java
public interface EstrategiaPago {
    void pagar(double monto);
}

public class CarritoCompra {
    private EstrategiaPago estrategiaPago;

    public void setEstrategiaPago(EstrategiaPago estrategiaPago) {
        this.estrategiaPago = estrategiaPago;
    }

    public void checkout() {
        // ... validaciones
        estrategiaPago.pagar(total);
    }
}
```

**Características**:
- Interfaz `EstrategiaPago` define contrato de pago
- Estrategias concretas: `PagoTarjeta`, `PagoEfectivo` (5% desc), `PagoPayPal`
- `CarritoCompra` permite cambiar estrategia en runtime

### 8. Chain of Responsibility (ValidadorPedido)

```java
public abstract class ValidadorPedido {
    protected ValidadorPedido siguiente;

    public void setSiguiente(ValidadorPedido siguiente) {
        this.siguiente = siguiente;
    }

    public abstract boolean validar(Pedido pedido);

    protected boolean validarSiguiente(Pedido pedido) {
        if (siguiente != null) {
            return siguiente.validar(pedido);
        }
        return true;
    }
}
```

**Características**:
- Clase abstracta con referencia al siguiente validador
- Validadores concretos: `ValidadorStock`, `ValidadorDireccion`, `ValidadorMontoPedido`, `ValidadorMetodoPago`
- Cadena configurada con `setSiguiente()`
- Validación se detiene en el primer fallo

### 9. Prototype (ProductoPrototype + RegistroPrototipos)

```java
public interface Prototype<T> {
    T clonar();
}

public class ProductoPrototype implements Prototype<ProductoPrototype> {
    private Map<String, String> especificaciones;

    // Constructor privado para clonación
    private ProductoPrototype(ProductoPrototype original) {
        this.nombre = original.nombre;
        this.precio = original.precio;
        // Deep copy del Map
        this.especificaciones = new HashMap<>(original.especificaciones);
    }

    @Override
    public ProductoPrototype clonar() {
        return new ProductoPrototype(this);
    }
}

public class RegistroPrototipos {
    private static RegistroPrototipos instance;
    private Map<String, ProductoPrototype> prototipos = new HashMap<>();

    private RegistroPrototipos() {
        // Cargar prototipos base (laptop, smartphone, libro)
    }

    public ProductoPrototype obtenerPrototipo(String tipo) {
        return prototipos.get(tipo).clonar();
    }
}
```

**Características**:
- Interfaz genérica `Prototype<T>` con tipo parametrizado
- Deep cloning mediante constructor de copia
- `RegistroPrototipos` es Singleton que mantiene prototipos base
- Clientes clonan y personalizan sin acoplarse a clases concretas
- Uso: `registro.obtenerPrototipo("laptop").clonar()`

### 10. Composite (ComponenteCatalogo)

```java
public abstract class ComponenteCatalogo {
    protected String nombre;

    public abstract void mostrarDetalle(String indentacion);
    public abstract double getPrecioTotal();

    public void agregar(ComponenteCatalogo componente) {
        throw new UnsupportedOperationException();
    }

    public void eliminar(ComponenteCatalogo componente) {
        throw new UnsupportedOperationException();
    }
}

public class ProductoItem extends ComponenteCatalogo {
    private Producto producto;

    @Override
    public double getPrecioTotal() {
        return producto.getPrecio();
    }
}

public class Categoria extends ComponenteCatalogo {
    private List<ComponenteCatalogo> hijos = new ArrayList<>();

    @Override
    public void agregar(ComponenteCatalogo componente) {
        hijos.add(componente);
    }

    @Override
    public double getPrecioTotal() {
        return hijos.stream()
                    .mapToDouble(ComponenteCatalogo::getPrecioTotal)
                    .sum();
    }
}

public class PaqueteProductos extends ComponenteCatalogo {
    private List<ComponenteCatalogo> productos = new ArrayList<>();
    private double porcentajeDescuento;

    @Override
    public double getPrecioTotal() {
        double subtotal = productos.stream()
                                    .mapToDouble(ComponenteCatalogo::getPrecioTotal)
                                    .sum();
        return subtotal * (1 - porcentajeDescuento / 100.0);
    }
}
```

**Características**:
- Component: `ComponenteCatalogo` con métodos abstractos y de gestión
- Leaf: `ProductoItem` - productos individuales
- Composite: `Categoria` - contiene productos y subcategorías
- Composite especial: `PaqueteProductos` - aplica descuento automático
- Cálculo recursivo de precios totales
- Tratamiento uniforme de objetos individuales y compuestos

### 11. Template Method (ProcesadorPedido)

```java
public abstract class ProcesadorPedido {
    // Template Method - no puede ser sobrescrito
    public final void procesarPedido(String numeroPedido, double monto) {
        verificarInventario();
        calcularCostos(monto);
        procesarPago(monto);

        if (requiereVerificacionAdicional()) {
            verificacionAdicional();
        }

        prepararEnvio();
        notificarCliente(numeroPedido);
        registrarOperacion(numeroPedido, monto);
    }

    // Pasos abstractos - deben ser implementados
    protected abstract void calcularCostos(double monto);
    protected abstract void prepararEnvio();
    protected abstract void notificarCliente(String numeroPedido);

    // Hook method - puede ser sobrescrito opcionalmente
    protected boolean requiereVerificacionAdicional() {
        return false;
    }

    // Pasos concretos - compartidos por todas las subclases
    private void verificarInventario() {
        System.out.println("   [✓] Inventario verificado");
    }

    private void procesarPago(double monto) {
        System.out.println("   [✓] Pago procesado: $" + monto);
    }
}

public class ProcesadorPedidoInternacional extends ProcesadorPedido {
    @Override
    protected void calcularCostos(double monto) {
        double impuestos = monto * 0.16;
        double aranceles = monto * 0.10;
        double envio = 25.00;
        double seguro = monto * 0.02;
        // ...
    }

    @Override
    protected boolean requiereVerificacionAdicional() {
        return true; // Pedidos internacionales requieren verificación aduanera
    }
}
```

**Características**:
- Método `final procesarPedido()` define esqueleto del algoritmo
- Pasos abstractos: deben implementarse en subclases
- Hook methods: opcionales, retornan valor por defecto
- Implementaciones: `ProcesadorPedidoNacional`, `ProcesadorPedidoInternacional`, `ProcesadorPedidoExpress`
- Garantiza flujo consistente mientras permite personalización

### 12. State (EstadoPedido + PedidoContext)

```java
public interface EstadoPedido {
    void siguiente(PedidoContext pedido);
    void anterior(PedidoContext pedido);
    void cancelar(PedidoContext pedido);
    void mostrarEstado();
    String getNombreEstado();
}

public class PedidoContext {
    private EstadoPedido estadoActual;
    private String numeroPedido;
    private double monto;

    public PedidoContext(String numeroPedido, double monto) {
        this.estadoActual = new EstadoNuevo(); // Estado inicial
        this.numeroPedido = numeroPedido;
        this.monto = monto;
    }

    public void setEstado(EstadoPedido estado) {
        this.estadoActual = estado;
    }

    public void avanzar() {
        estadoActual.siguiente(this); // Delegar al estado actual
    }

    public void retroceder() {
        estadoActual.anterior(this);
    }

    public void cancelar() {
        estadoActual.cancelar(this);
    }
}

public class EstadoNuevo implements EstadoPedido {
    @Override
    public void siguiente(PedidoContext pedido) {
        System.out.println("Pedido confirmado");
        pedido.setEstado(new EstadoConfirmado());
    }

    @Override
    public void cancelar(PedidoContext pedido) {
        System.out.println("Pedido cancelado");
        pedido.setEstado(new EstadoCancelado());
    }

    @Override
    public void anterior(PedidoContext pedido) {
        System.out.println("El pedido ya está en estado inicial");
    }
}
```

**Características**:
- Context: `PedidoContext` mantiene estado actual y delega operaciones
- State: `EstadoPedido` define interfaz para comportamiento específico de estado
- Estados concretos: `EstadoNuevo` → `EstadoConfirmado` → `EstadoEnviado` → `EstadoEntregado`
- Estado lateral: `EstadoCancelado` (accesible desde Nuevo/Confirmado)
- Transiciones manejadas por los propios estados
- Operaciones inválidas manejadas graciosamente

### 13. Facade (TiendaFacade)

```java
public class TiendaFacade {
    private String nombreTienda;

    public TiendaFacade(String nombreTienda) {
        this.nombreTienda = nombreTienda;
    }

    /**
     * Método de fachada que simplifica todo el proceso de compra:
     * 1. Crea productos (Factory)
     * 2. Crea pedido (Builder)
     * 3. Valida pedido (Chain of Responsibility)
     * 4. Procesa pago (Strategy)
     * 5. Gestiona estado del pedido (State)
     */
    public PedidoContext realizarCompraCompleta(
            String tipoProducto,
            String nombreProducto,
            double precio,
            String direccion,
            String numeroTarjeta) {

        // 1. Crear producto usando Factory
        Producto producto;
        if (tipoProducto.equals("libro")) {
            producto = ProductoFactory.crearLibro(nombreProducto, precio, "Autor");
        } else {
            producto = ProductoFactory.crearElectronico(nombreProducto, precio, 12);
        }

        // 2. Crear pedido usando Builder
        List<Producto> productos = new ArrayList<>();
        productos.add(producto);
        Pedido pedido = new Pedido.PedidoBuilder(productos, direccion)
            .conMetodoEnvio("Express")
            .esRegaloFlag(false)
            .conNotasEspeciales("Pedido desde facade")
            .construir();

        // 3. Validar pedido usando Chain of Responsibility
        ValidadorPedido cadena = construirCadenaValidacion();
        if (!cadena.validar(pedido)) {
            return null;
        }

        // 4. Procesar pago usando Strategy
        CarritoCompra carrito = new CarritoCompra();
        carrito.agregarProducto(producto);
        carrito.setEstrategiaPago(new PagoTarjeta(numeroTarjeta));
        carrito.checkout();

        // 5. Crear contexto de seguimiento usando State
        PedidoContext pedidoContext = new PedidoContext("FAC-" + System.currentTimeMillis(), precio);

        return pedidoContext;
    }

    public void compraRapida(String nombreProducto, double precio, String direccion) {
        // Simplifica aún más con configuración por defecto
    }
}
```

**Características**:
- Simplifica interacciones complejas entre 5 subsistemas diferentes
- Método principal `realizarCompraCompleta()` orquesta proceso de 5 pasos
- Encapsula lógica de coordinación entre patrones
- Método `compraRapida()` para operaciones con valores por defecto
- Cliente solo necesita conocer la fachada, no los subsistemas
- Reduce acoplamiento entre cliente y subsistemas

### 14. Proxy (ProductoPremiumProxy)

```java
public interface ProductoPremium {
    void mostrarDetalles();
    void descargarContenidoDigital();
}

public class ProductoPremiumReal implements ProductoPremium {
    private String nombre;
    private String contenidoDigital;

    public ProductoPremiumReal(String nombre) {
        this.nombre = nombre;
        cargarContenidoPesado(); // Operación costosa
    }

    private void cargarContenidoPesado() {
        System.out.println("Cargando contenido premium pesado...");
        try {
            Thread.sleep(500); // Simula operación costosa
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        this.contenidoDigital = "Contenido digital de alta calidad para " + nombre;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Producto Premium: " + nombre);
        System.out.println("Contenido: " + contenidoDigital);
    }
}

public class ProductoPremiumProxy implements ProductoPremium {
    private ProductoPremiumReal productoReal;
    private String nombre;
    private boolean usuarioAutenticado;
    private String nivelSuscripcion;

    public ProductoPremiumProxy(String nombre) {
        this.nombre = nombre;
        this.usuarioAutenticado = false;
        this.nivelSuscripcion = "FREE";
    }

    @Override
    public void mostrarDetalles() {
        // Control de acceso
        if (!usuarioAutenticado) {
            System.out.println("⚠ Debes iniciar sesión para ver detalles premium");
            return;
        }

        // Lazy loading - crear objeto real solo cuando se necesita
        if (productoReal == null) {
            productoReal = new ProductoPremiumReal(nombre);
        }

        productoReal.mostrarDetalles();
    }

    @Override
    public void descargarContenidoDigital() {
        if (!usuarioAutenticado) {
            System.out.println("⚠ Debes iniciar sesión");
            return;
        }

        if (!nivelSuscripcion.equals("PREMIUM")) {
            System.out.println("⚠ Se requiere suscripción PREMIUM");
            return;
        }

        if (productoReal == null) {
            productoReal = new ProductoPremiumReal(nombre);
        }

        System.out.println("✓ Descargando contenido digital...");
    }

    public void autenticar(boolean autenticado) {
        this.usuarioAutenticado = autenticado;
    }

    public void actualizarSuscripcion(String nivel) {
        this.nivelSuscripcion = nivel;
    }
}
```

**Características**:
- Interfaz `ProductoPremium` define contrato para Subject
- `ProductoPremiumReal` es el RealSubject con inicialización costosa
- `ProductoPremiumProxy` implementa:
  - **Lazy loading**: crea RealSubject solo cuando se necesita
  - **Control de acceso**: verifica autenticación y nivel de suscripción
  - **Protección**: valida permisos antes de delegar
- Proxy y RealSubject comparten misma interfaz
- Cliente trabaja con proxy de forma transparente

### 15. Command (GestorPromociones + Commands)

```java
public interface Command {
    void ejecutar();
    void deshacer();
    String getDescripcion();
}

public class CarritoCompraCommand {
    private double descuentoActual = 0.0;
    private List<Double> historialDescuentos = new ArrayList<>();

    public void aplicarDescuentoPorcentaje(double porcentaje) {
        historialDescuentos.add(descuentoActual);
        descuentoActual = porcentaje;
    }

    public void removerDescuento() {
        historialDescuentos.add(descuentoActual);
        descuentoActual = 0.0;
    }

    public void deshacerUltimaOperacion() {
        if (!historialDescuentos.isEmpty()) {
            descuentoActual = historialDescuentos.remove(historialDescuentos.size() - 1);
        }
    }

    public double getDescuentoActual() {
        return descuentoActual;
    }
}

public class AplicarDescuentoPorcentajeCommand implements Command {
    private CarritoCompraCommand carrito;
    private double porcentaje;
    private double descuentoAnterior;

    public AplicarDescuentoPorcentajeCommand(CarritoCompraCommand carrito, double porcentaje) {
        this.carrito = carrito;
        this.porcentaje = porcentaje;
    }

    @Override
    public void ejecutar() {
        descuentoAnterior = carrito.getDescuentoActual();
        carrito.aplicarDescuentoPorcentaje(porcentaje);
    }

    @Override
    public void deshacer() {
        carrito.aplicarDescuentoPorcentaje(descuentoAnterior);
    }

    @Override
    public String getDescripcion() {
        return "Aplicar descuento del " + porcentaje + "%";
    }
}

public class GestorPromociones {
    private List<Command> historial = new ArrayList<>();
    private int posicionActual = -1;

    public void ejecutarComando(Command comando) {
        // Eliminar comandos posteriores si estamos en medio del historial
        while (historial.size() > posicionActual + 1) {
            historial.remove(historial.size() - 1);
        }

        comando.ejecutar();
        historial.add(comando);
        posicionActual++;
    }

    public void deshacer() {
        if (posicionActual >= 0) {
            Command comando = historial.get(posicionActual);
            comando.deshacer();
            posicionActual--;
        }
    }

    public void rehacer() {
        if (posicionActual < historial.size() - 1) {
            posicionActual++;
            Command comando = historial.get(posicionActual);
            comando.ejecutar();
        }
    }

    public void mostrarHistorial() {
        for (int i = 0; i < historial.size(); i++) {
            String marcador = (i == posicionActual) ? " <--" : "";
            System.out.println((i + 1) + ". " + historial.get(i).getDescripcion() + marcador);
        }
    }
}
```

**Características**:
- Interfaz `Command` con métodos `ejecutar()`, `deshacer()`, `getDescripcion()`
- Receiver: `CarritoCompraCommand` que conoce cómo realizar operaciones
- Comandos concretos: `AplicarDescuentoPorcentajeCommand`, `AplicarDescuentoFijoCommand`, `RemoverDescuentoCommand`
- Invoker: `GestorPromociones` gestiona historial y posición actual
- Soporte completo para undo/redo con navegación en historial
- Cada comando guarda estado necesario para deshacer
- Historial auditable de todas las operaciones

### 16. Iterator (Catalogo + Iteradores)

```java
public interface Iterator<T> {
    boolean hasNext();
    T next();
    void reset();
}

public interface Aggregate<T> {
    Iterator<T> crearIterador();
}

public class ItemCatalogo {
    private String nombre;
    private double precio;
    private String categoria;
    private boolean enStock;
    private int popularidad;

    // Constructor, getters, toString
}

public class Catalogo implements Aggregate<ItemCatalogo> {
    private List<ItemCatalogo> items = new ArrayList<>();

    public void agregarItem(ItemCatalogo item) {
        items.add(item);
    }

    @Override
    public Iterator<ItemCatalogo> crearIterador() {
        return new CatalogoIterator(items);
    }

    public Iterator<ItemCatalogo> crearIteradorPorCategoria(String categoria) {
        return new CatalogoIteratorPorCategoria(items, categoria);
    }

    public Iterator<ItemCatalogo> crearIteradorEnStock() {
        return new CatalogoIteratorEnStock(items);
    }

    public Iterator<ItemCatalogo> crearIteradorPorPrecio() {
        return new CatalogoIteratorPorPrecio(items);
    }

    public Iterator<ItemCatalogo> crearIteradorPorPopularidad() {
        return new CatalogoIteratorPorPopularidad(items);
    }
}

public class CatalogoIteratorPorCategoria implements Iterator<ItemCatalogo> {
    private List<ItemCatalogo> itemsFiltrados;
    private int posicion;

    public CatalogoIteratorPorCategoria(List<ItemCatalogo> items, String categoria) {
        this.itemsFiltrados = new ArrayList<>();
        this.posicion = 0;

        // Filtrar por categoría
        for (ItemCatalogo item : items) {
            if (item.getCategoria().equals(categoria)) {
                itemsFiltrados.add(item);
            }
        }
    }

    @Override
    public boolean hasNext() {
        return posicion < itemsFiltrados.size();
    }

    @Override
    public ItemCatalogo next() {
        if (!hasNext()) {
            return null;
        }
        ItemCatalogo item = itemsFiltrados.get(posicion);
        posicion++;
        return item;
    }

    @Override
    public void reset() {
        posicion = 0;
    }
}

public class CatalogoIteratorPorPrecio implements Iterator<ItemCatalogo> {
    private List<ItemCatalogo> itemsOrdenados;
    private int posicion;

    public CatalogoIteratorPorPrecio(List<ItemCatalogo> items) {
        this.itemsOrdenados = new ArrayList<>(items);
        this.posicion = 0;

        // Ordenar por precio (menor a mayor)
        Collections.sort(itemsOrdenados, new Comparator<ItemCatalogo>() {
            @Override
            public int compare(ItemCatalogo i1, ItemCatalogo i2) {
                return Double.compare(i1.getPrecio(), i2.getPrecio());
            }
        });
    }

    @Override
    public boolean hasNext() {
        return posicion < itemsOrdenados.size();
    }

    @Override
    public ItemCatalogo next() {
        if (!hasNext()) {
            return null;
        }
        ItemCatalogo item = itemsOrdenados.get(posicion);
        posicion++;
        return item;
    }

    @Override
    public void reset() {
        posicion = 0;
    }
}
```

**Características**:
- Interfaz genérica `Iterator<T>` con métodos `hasNext()`, `next()`, `reset()`
- Interfaz `Aggregate<T>` define método factory para crear iteradores
- ConcreteAggregate: `Catalogo` con 5 métodos factory diferentes
- 5 iteradores concretos:
  - `CatalogoIterator`: iteración simple en orden de inserción
  - `CatalogoIteratorPorCategoria`: filtra por categoría específica
  - `CatalogoIteratorEnStock`: solo productos disponibles
  - `CatalogoIteratorPorPrecio`: ordena de menor a mayor precio
  - `CatalogoIteratorPorPopularidad`: ordena por popularidad (mayor a menor)
- Cada iterador encapsula lógica de filtrado/ordenamiento
- Permite recorrer misma colección de múltiples formas
- Usa `Collections.sort()` con `Comparator` anónimo para ordenamiento

## Dependencias entre Paquetes

```
patrones.creacional.factory (Producto)
    ↓
    ├─→ patrones.creacional.builder (Pedido usa List<Producto>)
    ├─→ patrones.creacional.prototype (ProductoPrototype - jerarquía separada)
    ├─→ patrones.estructural.decorator (ProductoDecorador extiende Producto)
    ├─→ patrones.estructural.composite (ProductoItem extiende ComponenteCatalogo)
    ├─→ patrones.estructural.facade (TiendaFacade coordina Factory, Builder, Chain, Strategy, State)
    ├─→ patrones.estructural.proxy (ProductoPremiumProxy - jerarquía separada)
    ├─→ patrones.comportamiento.strategy (CarritoCompra usa List<Producto>)
    ├─→ patrones.comportamiento.command (CarritoCompraCommand - receiver)
    └─→ patrones.comportamiento.iterator (ItemCatalogo - jerarquía separada)

patrones.creacional.builder (Pedido)
    ↓
    ├─→ patrones.comportamiento.chain (ValidadorPedido valida Pedido)
    ├─→ patrones.comportamiento.template (ProcesadorPedido - pedidos nacionales/internacionales)
    ├─→ patrones.comportamiento.state (PedidoContext - manejo de estados del pedido)
    └─→ patrones.estructural.facade (TiendaFacade usa Builder para crear pedidos)
```

## Características del Proyecto

| Aspecto | Detalle |
|---------|---------|
| **Archivos** | 68 archivos .java organizados en 16 paquetes |
| **Líneas en Main** | ~520 líneas demostrando 16 patrones |
| **Patrones** | 16 patrones Gang of Four implementados |
| **Compilación** | Requiere `javac` (Java Compiler) |
| **Ejecución** | `java Main` desde directorio src |
| **Tipado** | Estático (fuertemente tipado) |
| **Interfaces** | Palabra clave `interface` para contratos |
| **Singleton** | Constructor privado + getInstance() sincronizado |
| **Paquetes** | Declaración `package` explícita por archivo |
| **Generics** | `Prototype<T>`, `Iterator<T>`, `Aggregate<T>`, `List<Producto>`, `Map<String,String>` |

## Conceptos Clave de Java

### Clases Abstractas

```java
public abstract class Producto {
    protected String nombre;
    protected double precio;

    public abstract void mostrarInfo(); // Método abstracto
}
```

### Interfaces

```java
public interface ServicioEnvio {
    void enviarPaquete(String direccion, double peso);
    double calcularCosto(String direccion, double peso);
    String obtenerEstado();
}
```

### Polimorfismo

```java
Producto libro = ProductoFactory.crearLibro("Test", 10.0, "Autor");
Producto decorado = new EnvolturaRegaloDecorador(libro);
decorado.mostrarInfo(); // Polimorfismo en acción
```

### Generics

```java
private List<Producto> productos = new ArrayList<>();
private List<Observer> clientes = new ArrayList<>();
```

## Testing

Para probar patrones individuales, puedes crear clases de prueba:

```java
public class TestSingleton {
    public static void main(String[] args) {
        DatabaseConnection db1 = DatabaseConnection.getInstance();
        DatabaseConnection db2 = DatabaseConnection.getInstance();
        System.out.println("¿Misma instancia? " + (db1 == db2)); // true
    }
}
```

## Compilación con Maven (Opcional)

Puedes agregar un `pom.xml` para usar Maven:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0">
    <modelVersion>4.0.0</modelVersion>
    <groupId>com.patrones</groupId>
    <artifactId>patrones-diseno</artifactId>
    <version>1.0-SNAPSHOT</version>

    <properties>
        <maven.compiler.source>8</maven.compiler.source>
        <maven.compiler.target>8</maven.compiler.target>
    </properties>
</project>
```

## Compilación con Gradle (Opcional)

O usar `build.gradle`:

```gradle
apply plugin: 'java'
apply plugin: 'application'

sourceCompatibility = 1.8
mainClassName = 'Main'

sourceSets {
    main {
        java {
            srcDirs = ['src']
        }
    }
}
```

## Próximos Pasos Sugeridos

1. **Testing**: Agregar pruebas unitarias con JUnit 5
2. **Documentación**: Agregar Javadoc a todas las clases
3. **Logging**: Reemplazar System.out con framework de logging (SLF4J, Log4j2)
4. **Build Tools**: Configurar Maven o Gradle para gestión de dependencias
5. **API REST**: Exponer funcionalidad con Spring Boot
6. **Persistencia**: Integrar con JPA/Hibernate para persistencia real
7. **Streams**: Usar Java 8 Streams para operaciones con colecciones
8. **Programación Funcional**: Aprovechar lambdas y referencias de métodos

## Recursos Adicionales

- **Documentación Principal**: Ver `README.md` para introducción general
- **Guía Claude Code**: Ver `CLAUDE.md` para arquitectura completa y comandos de compilación
- **Diagramas UML**: Ver `diagrama_clases.puml` y `diagrama_secuencia.puml`
- **Historias de Usuario**: Ver `HISTORIAS_USUARIOS.md` para requisitos completos de los 16 patrones
- **Gang of Four**: "Design Patterns: Elements of Reusable Object-Oriented Software"

## Licencia

Proyecto educacional de código abierto para aprendizaje de patrones de diseño.

---

*Proyecto educacional - Diciembre 2025*
*Implementa 16 patrones de diseño Gang of Four con sintaxis y convenciones de Java*

**Patrones implementados**: Singleton • Factory • Builder • Prototype • Decorator • Adapter • Composite • Facade • Proxy • Observer • Strategy • Chain • Template • State • Command • Iterator
