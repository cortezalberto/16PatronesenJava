# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

This is a **Java educational project** demonstrating **16 design patterns** (Gang of Four) in an e-commerce context:

### Creational Patterns (4):
1. **Singleton**: DatabaseConnection - single database connection instance
2. **Factory**: ProductoFactory - creates Libro and Electronico products
3. **Builder**: PedidoBuilder - constructs complex orders with multiple options
4. **Prototype**: ProductoPrototype + RegistroPrototipos - clone products to create variants

### Structural Patterns (5):
5. **Decorator**: ProductoDecorador - adds functionalities to products (gift wrap, insurance, extended warranty)
6. **Adapter**: Shipping system adapters - integrates DHL, FedEx, and Correos with unified interface
7. **Composite**: ComponenteCatalogo - manages product categories and bundles hierarchically
8. **Facade**: TiendaFacade - simplifies complex purchase operations across multiple subsystems
9. **Proxy**: ProductoPremiumProxy - controls access to premium products with lazy loading and authentication

### Behavioral Patterns (7):
10. **Observer**: Tienda/Cliente - notifies subscribed customers of new offers
11. **Strategy**: EstrategiaPago - different payment methods (card, cash, PayPal)
12. **Chain of Responsibility**: ValidadorPedido - validates orders through sequential checks
13. **Template Method**: ProcesadorPedido - defines order processing workflow with customizable steps
14. **State**: EstadoPedido - manages order state transitions (Nuevo → Confirmado → Enviado → Entregado)
15. **Command**: GestorPromociones - encapsulates discount operations with undo/redo support
16. **Iterator**: Catalogo - provides multiple ways to traverse product collections with filtering

## Project Structure

```
patronesJava8-main/
├── src/
│   ├── Main.java                                    # Entry point (~350 lines)
│   └── patrones/
│       ├── creacional/                              # Creational Patterns
│       │   ├── singleton/
│       │   │   └── DatabaseConnection.java
│       │   ├── factory/
│       │   │   ├── Producto.java                    # Abstract base class
│       │   │   ├── Libro.java
│       │   │   ├── Electronico.java
│       │   │   └── ProductoFactory.java
│       │   ├── builder/
│       │   │   └── Pedido.java                      # Contains static PedidoBuilder inner class
│       │   └── prototype/                           # NEW
│       │       ├── Prototype.java                   # Generic interface
│       │       ├── ProductoPrototype.java
│       │       └── RegistroPrototipos.java          # Singleton registry
│       ├── estructural/                             # Structural Patterns
│       │   ├── decorator/
│       │   │   ├── ProductoDecorador.java           # Abstract decorator
│       │   │   ├── EnvolturaRegaloDecorador.java
│       │   │   ├── SeguroDecorador.java
│       │   │   └── GarantiaExtendidaDecorador.java
│       │   ├── adapter/
│       │   │   ├── ServicioEnvio.java               # Target interface
│       │   │   ├── SistemaDHL.java                  # Adaptee
│       │   │   ├── SistemaFedEx.java                # Adaptee
│       │   │   ├── SistemaCorreos.java              # Adaptee
│       │   │   ├── AdaptadorDHL.java
│       │   │   ├── AdaptadorFedEx.java
│       │   │   └── AdaptadorCorreos.java
│       │   ├── composite/
│       │   │   ├── ComponenteCatalogo.java          # Component base
│       │   │   ├── ProductoItem.java                # Leaf
│       │   │   ├── Categoria.java                   # Composite
│       │   │   └── PaqueteProductos.java            # Composite with discount
│       │   ├── facade/                              # NEW
│       │   │   └── TiendaFacade.java                # Facade for purchase operations
│       │   └── proxy/                               # NEW
│       │       ├── ProductoPremium.java             # Subject interface
│       │       ├── ProductoPremiumReal.java         # RealSubject
│       │       └── ProductoPremiumProxy.java        # Proxy with access control
│       └── comportamiento/                          # Behavioral Patterns
│           ├── observer/
│           │   ├── Observer.java                    # Interface
│           │   ├── Cliente.java
│           │   └── Tienda.java
│           ├── strategy/
│           │   ├── EstrategiaPago.java              # Interface
│           │   ├── CarritoCompra.java
│           │   ├── PagoTarjeta.java
│           │   ├── PagoEfectivo.java
│           │   └── PagoPayPal.java
│           ├── chain/
│           │   ├── ValidadorPedido.java             # Abstract handler
│           │   ├── ValidadorStock.java
│           │   ├── ValidadorDireccion.java
│           │   ├── ValidadorMontoPedido.java
│           │   └── ValidadorMetodoPago.java
│           ├── template/
│           │   ├── ProcesadorPedido.java            # Abstract template
│           │   ├── ProcesadorPedidoNacional.java
│           │   ├── ProcesadorPedidoInternacional.java
│           │   └── ProcesadorPedidoExpress.java
│           ├── state/
│           │   ├── EstadoPedido.java                # State interface
│           │   ├── PedidoContext.java               # Context
│           │   ├── EstadoNuevo.java
│           │   ├── EstadoConfirmado.java
│           │   ├── EstadoEnviado.java
│           │   ├── EstadoEntregado.java
│           │   └── EstadoCancelado.java
│           ├── command/                             # NEW
│           │   ├── Command.java                     # Command interface
│           │   ├── CarritoCompraCommand.java        # Receiver
│           │   ├── AplicarDescuentoPorcentajeCommand.java
│           │   ├── AplicarDescuentoFijoCommand.java
│           │   ├── RemoverDescuentoCommand.java
│           │   └── GestorPromociones.java           # Invoker
│           └── iterator/                            # NEW
│               ├── Iterator.java                    # Iterator interface
│               ├── Aggregate.java                   # Aggregate interface
│               ├── ItemCatalogo.java                # Catalog item
│               ├── Catalogo.java                    # ConcreteAggregate
│               ├── CatalogoIterator.java            # Basic iterator
│               ├── CatalogoIteratorPorCategoria.java
│               ├── CatalogoIteratorEnStock.java
│               ├── CatalogoIteratorPorPrecio.java
│               └── CatalogoIteratorPorPopularidad.java
├── out/                                             # Compiled .class files
├── README.md                                        # Main documentation
├── README_JAVA.md                                   # Detailed Java implementation docs
├── HISTORIAS_USUARIOS.md                            # Complete user stories (HU-001 to HU-016)
├── diagrama_clases.puml                             # PlantUML class diagram
├── diagrama_secuencia.puml                          # PlantUML sequence diagram
├── Patrones.png                                     # Class diagram image
└── secuencia.png                                    # Sequence diagram image
```

**Total:** 68 Java files organized by pattern type (16 patterns implemented)

**Important files:**
- `HISTORIAS_USUARIOS.md`: Complete user stories with acceptance criteria and implementation details for all patterns
- `README_JAVA.md`: Complete Java implementation documentation with language-specific details
- `diagrama_clases.puml`: PlantUML class diagram showing design patterns with color coding
- `diagrama_secuencia.puml`: PlantUML sequence diagram of Main.main() execution flow

## Build and Run

Java JDK 8 or higher required. No external dependencies.

**Compile the project:**
```bash
cd src
find . -name "*.java" > sources.txt
javac -encoding UTF-8 @sources.txt
```

**On Windows PowerShell:**
```powershell
cd src
Get-ChildItem -Recurse -Filter *.java | Select-Object -ExpandProperty FullName | Out-File -Encoding utf8 sources.txt
javac -encoding UTF-8 @sources.txt
```

**Run the demo:**
```bash
cd src
java Main
```

**Clean compiled files:**
```bash
cd src
find . -name "*.class" -delete
rm sources.txt
```

**Expected output:**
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
=====================================================
```

**Notes:**
- Requires compilation before execution
- Uses UTF-8 encoding for Spanish characters
- No external dependencies (pure Java)
- Method names follow camelCase convention
- Classes follow PascalCase convention

## Architecture Notes

- **Product hierarchy**: Abstract `Producto` class with `Libro` and `Electronico` subclasses
- **Observer pattern**: `Tienda` maintains a list of `Observer` implementations and notifies them via `notificarClientes()`
- **Strategy pattern**: `CarritoCompra` holds a reference to `EstrategiaPago` interface, allowing runtime switching between payment methods
- **Singleton pattern**: Uses synchronized `getInstance()` method with private constructor for thread-safe single instance
- **Prototype pattern**: Uses deep cloning with copy constructor; `RegistroPrototipos` acts as a centralized prototype registry
- **Composite pattern**: Tree structure with `ComponenteCatalogo` as component, `ProductoItem` as leaf, and `Categoria`/`PaqueteProductos` as composites
- **Facade pattern**: `TiendaFacade` simplifies complex operations by coordinating Factory, Builder, Chain, Strategy, and State patterns
- **Proxy pattern**: `ProductoPremiumProxy` implements lazy loading and access control for premium products based on authentication and subscription
- **Template Method**: `ProcesadorPedido` defines the algorithm skeleton with `final` template method and `abstract`/hookable steps
- **State pattern**: `PedidoContext` delegates behavior to current `EstadoPedido`; state transitions handled by state objects themselves
- **Command pattern**: `GestorPromociones` encapsulates discount operations as commands with undo/redo history
- **Iterator pattern**: `Catalogo` provides 5 different iterators for traversing products with various filters and sorting options
- All functionality is demonstrated in Main.java with comprehensive examples

## Main.java Demonstration Flow

The Main.java file executes a complete demonstration of all 16 patterns:

1. **Singleton Pattern** (lines 28-33): Creates two DatabaseConnection instances and verifies they reference the same object using `==`
2. **Factory Pattern** (lines 38-48): Creates Libro and Electronico products using ProductoFactory static methods, displays product info
3. **Observer Pattern** (lines 53-71): Creates Tienda "TechStore", subscribes 3 Cliente observers, publishes offers, demonstrates unsubscribe
4. **Strategy Pattern** (lines 76-97): Creates 3 CarritoCompra with different payment strategies (card, cash with 5% discount, PayPal)
5. **Decorator Pattern** (lines 102-124): Demonstrates adding gift wrap, insurance, and extended warranty to products; shows multiple decorators stacked
6. **Builder Pattern** (lines 129-153): Creates simple and complex orders with PedidoBuilder using fluent interface
7. **Chain of Responsibility** (lines 158-184): Configures validation chain (Stock → Address → Amount → Payment) and validates two orders
8. **Adapter Pattern** (lines 189-216): Demonstrates sending packages with DHL, FedEx, and Correos using unified ServicioEnvio interface
9. **Prototype Pattern** (lines 225-249): Clones products from registry, personalizes them, demonstrates they are independent instances
10. **Composite Pattern** (lines 254-283): Creates category hierarchy (Electrónica → Computadoras/Accesorios) and product bundles with automatic discounts
11. **Template Method** (lines 288-300): Processes national, international, and express orders using same template with different implementations
12. **State Pattern** (lines 305-338): Demonstrates order state transitions (normal flow and cancellation flow) with state-specific behavior
13. **Facade Pattern** (lines 345-365): Simplifies complex purchase process with `realizarCompraCompleta()`, demonstrates quick purchase and order tracking
14. **Proxy Pattern** (lines 370-402): Controls access to premium content based on authentication and subscription level, demonstrates lazy loading
15. **Command Pattern** (lines 407-447): Applies discounts with undo/redo support, demonstrates command history and state restoration
16. **Iterator Pattern** (lines 452-510): Traverses catalog with multiple iterators - by category, stock, price range, and popularity

## Design Pattern Details

### Creational Patterns

**Singleton (DatabaseConnection):**
- Uses private constructor to prevent direct instantiation
- `getInstance()` static method with `synchronized` for thread safety
- Static field stores single instance
- Connection string: mysql://localhost:3306/midb

**Factory (ProductoFactory):**
- Static factory methods: `crearLibro()`, `crearElectronico()`, `crearProducto()`
- `crearProducto()` uses type string to determine product type
- Raises exception for invalid types

**Builder (Pedido + PedidoBuilder):**
- Static inner class `PedidoBuilder` constructs Pedido objects
- Fluent interface with methods returning `this`
- Required params: `List<Producto>` + `direccionEnvio`; Optional: shipping method, gift options, notes
- `construir()` method returns final Pedido object

**Prototype (ProductoPrototype + RegistroPrototipos):**
- Interface `Prototype<T>` with generic type parameter
- Deep cloning via copy constructor (clones HashMap of specifications)
- `RegistroPrototipos` singleton maintains pre-configured prototypes (laptop, smartphone, libro)
- Clients clone from registry and customize: `registro.obtenerPrototipo("laptop").clonar()`
- Use case: Create product variants without coupling to concrete classes

### Structural Patterns

**Decorator (ProductoDecorador):**
- Abstract class extending Producto, wraps another Producto
- Concrete decorators: `EnvolturaRegaloDecorador` (+$3.50), `SeguroDecorador` (+10%), `GarantiaExtendidaDecorador` ($2.50/month)
- Decorators are stackable - can apply multiple to same product
- Each overrides `getPrecio()` and `mostrarInfo()` to add functionality

**Adapter (ServicioEnvio):**
- Target interface: `ServicioEnvio` (`enviarPaquete`, `calcularCosto`, `obtenerEstado`)
- Adaptees: `SistemaDHL` (kg), `SistemaFedEx` (lbs), `SistemaCorreos` (grams)
- Adapters convert units and delegate to external systems
- Unified interface allows switching shipping providers seamlessly

**Composite (ComponenteCatalogo):**
- Component: `ComponenteCatalogo` (abstract base with `mostrarDetalle()`, `getPrecioTotal()`)
- Leaf: `ProductoItem` - individual products
- Composite: `Categoria` - contains products and subcategories; calculates total price recursively
- Composite: `PaqueteProductos` - bundle with automatic discount percentage
- Tree structure allows uniform treatment of individual products and compositions
- Use case: Display catalog hierarchy, calculate prices for categories and bundles

**Facade (TiendaFacade):**
- Provides simplified interface for complex purchase operations
- Coordinates multiple subsystems: Factory, Builder, Chain, Strategy, State
- Method `realizarCompraCompleta()` orchestrates: product creation → order building → validation → payment → tracking
- Additional convenience methods: `compraRapida()`, `consultarEstadoPedido()`
- Hides complexity from client; client only needs to call one method instead of coordinating 5+ subsystems
- Use case: Simplify end-to-end purchase flow for external clients or UI layers

**Proxy (ProductoPremiumProxy):**
- Subject interface: `ProductoPremium` defines contract for premium products
- RealSubject: `ProductoPremiumReal` - expensive object with actual business logic
- Proxy: `ProductoPremiumProxy` - controls access to real subject
- Implements lazy loading: real object created only when needed (not in constructor)
- Implements access control: checks authentication and subscription level before delegating
- Methods: `mostrarDetalles()` (requires auth), `descargarContenidoDigital()` (requires premium subscription)
- Proxy can update auth state: `actualizarAutenticacion()`, `actualizarSuscripcion()`
- Use case: Control access to premium content, defer expensive object creation

### Behavioral Patterns

**Observer (Tienda + Cliente):**
- Tienda = Subject, Cliente = ConcreteObserver implementing Observer interface
- Methods: `suscribir()`, `desuscribir()`, `notificarClientes()`, `nuevaOferta()`
- All observers notified synchronously when offer published

**Strategy (CarritoCompra + EstrategiaPago):**
- Three strategies: `PagoTarjeta`, `PagoEfectivo` (5% discount), `PagoPayPal`
- CarritoCompra = Context
- `setEstrategiaPago()` allows runtime strategy switching
- `checkout()` validates: cart not empty, payment method selected

**Chain of Responsibility (ValidadorPedido):**
- Abstract handler with `setSiguiente()` to build chain
- Concrete handlers: `ValidadorStock`, `ValidadorDireccion`, `ValidadorMontoPedido` ($10-$5000), `ValidadorMetodoPago`
- Each `validar()` method checks its condition and calls `validarSiguiente()`
- Chain stops on first failure, returns false; returns true if all pass

**Template Method (ProcesadorPedido):**
- Abstract class with `final` template method `procesarPedido()`
- Template method defines algorithm skeleton (6 steps): verify inventory → calculate costs → process payment → [optional verification] → prepare shipment → notify customer → log operation
- Abstract methods (must implement): `calcularCostos()`, `prepararEnvio()`, `notificarCliente()`
- Hook method: `requiereVerificacionAdicional()` - returns false by default, overridden by international processor
- Concrete implementations: `ProcesadorPedidoNacional` (16% tax + $5 shipping), `ProcesadorPedidoInternacional` (16% tax + 10% tariffs + $25 shipping + 2% insurance + customs verification), `ProcesadorPedidoExpress` (16% tax + $15 express shipping + fast inventory check)
- Use case: Ensure consistent order processing flow while allowing customization per order type

**State (EstadoPedido + PedidoContext):**
- Context: `PedidoContext` maintains current state and delegates operations
- State interface: `EstadoPedido` defines `siguiente()`, `anterior()`, `cancelar()`, `mostrarEstado()`, `getNombreEstado()`
- Concrete states: `EstadoNuevo` → `EstadoConfirmado` → `EstadoEnviado` → `EstadoEntregado` (terminal state)
- Side state: `EstadoCancelado` (terminal state, reachable from Nuevo/Confirmado)
- State transitions managed by state objects themselves (encapsulation of state-specific behavior)
- Invalid operations handled gracefully (e.g., can't cancel shipped order, can't advance completed order)
- Use case: Model order lifecycle with state-specific behavior and valid transitions

**Command (GestorPromociones + Commands):**
- Command interface: `Command` with methods `ejecutar()`, `deshacer()`, `getDescripcion()`
- Receiver: `CarritoCompraCommand` - knows how to perform discount operations
- Concrete commands: `AplicarDescuentoPorcentajeCommand`, `AplicarDescuentoFijoCommand`, `RemoverDescuentoCommand`
- Invoker: `GestorPromociones` - maintains command history and executes commands
- Supports undo: each command stores previous state and can revert changes
- Supports redo: can re-execute undone commands
- History tracking: `mostrarHistorial()` displays all executed commands with current position
- Use case: Apply discounts with full undo/redo support, audit trail of promotions

**Iterator (Catalogo + Iterators):**
- Iterator interface: `Iterator<T>` with methods `hasNext()`, `next()`, `reset()`
- Aggregate interface: `Aggregate<T>` with method `crearIterator()`
- ConcreteAggregate: `Catalogo` - collection of `ItemCatalogo` products
- ConcreteIterators (5 implementations):
  - `CatalogoIterator` - basic sequential iteration
  - `CatalogoIteratorPorCategoria` - filter by category
  - `CatalogoIteratorEnStock` - filter products in stock
  - `CatalogoIteratorPorPrecio` - filter by price range
  - `CatalogoIteratorPorPopularidad` - sort by popularity (5-star rating)
- Hides internal collection structure (List) from clients
- Allows multiple simultaneous iterations with different filters
- Use case: Provide flexible product browsing with filtering and sorting

## Java Implementation Details

### Abstract Classes
Uses the `abstract` keyword for partial implementations:

```java
public abstract class Producto {
    protected String nombre;
    protected double precio;

    public abstract void mostrarInfo();
}
```

### Interfaces
Uses the `interface` keyword for contracts:

```java
public interface EstrategiaPago {
    void pagar(double monto);
}
```

### Singleton Pattern
Uses synchronized method with private constructor:

```java
public class DatabaseConnection {
    private static DatabaseConnection instance;

    private DatabaseConnection() {
        // initialization code
    }

    public static synchronized DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }
}
```

### Prototype Pattern
Uses copy constructor for deep cloning:

```java
public class ProductoPrototype implements Prototype<ProductoPrototype> {
    private Map<String, String> especificaciones;

    // Constructor privado para clonación
    private ProductoPrototype(ProductoPrototype original) {
        this.nombre = original.nombre;
        this.precio = original.precio;
        // Deep copy of Map
        this.especificaciones = new HashMap<>(original.especificaciones);
    }

    @Override
    public ProductoPrototype clonar() {
        return new ProductoPrototype(this);
    }
}
```

### Template Method Pattern
Uses `final` to prevent overriding of template method:

```java
public abstract class ProcesadorPedido {
    // Template Method - cannot be overridden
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

    // Abstract steps - must be implemented
    protected abstract void calcularCostos(double monto);
    protected abstract void prepararEnvio();
    protected abstract void notificarCliente(String numeroPedido);

    // Hook method - optional override
    protected boolean requiereVerificacionAdicional() {
        return false;
    }
}
```

### State Pattern
Uses delegation to state objects:

```java
public class PedidoContext {
    private EstadoPedido estadoActual;

    public PedidoContext(String numeroPedido, double monto) {
        this.estadoActual = new EstadoNuevo();
    }

    public void setEstado(EstadoPedido estado) {
        this.estadoActual = estado;
    }

    public void avanzar() {
        estadoActual.siguiente(this); // Delegate to current state
    }
}

public class EstadoNuevo implements EstadoPedido {
    @Override
    public void siguiente(PedidoContext pedido) {
        pedido.setEstado(new EstadoConfirmado()); // Transition to next state
    }
}
```

### Static Methods
Uses `static` keyword for factory methods:

```java
public class ProductoFactory {
    public static Libro crearLibro(String nombre, double precio, String autor) {
        return new Libro(nombre, precio, autor);
    }
}
```

### Static Inner Classes
PedidoBuilder is a static inner class:

```java
public class Pedido {
    private Pedido(PedidoBuilder builder) { ... }

    public static class PedidoBuilder {
        public PedidoBuilder conMetodoEnvio(String metodo) {
            this.metodoEnvio = metodo;
            return this; // Fluent interface
        }

        public Pedido construir() {
            return new Pedido(this);
        }
    }
}
```

### Generics
Uses Java generics for type-safe collections and interfaces:

```java
private List<Producto> productos = new ArrayList<>();
private List<Observer> clientes = new ArrayList<>();
private Map<String, String> especificaciones = new HashMap<>();

public interface Prototype<T> {
    T clonar();
}
```

## Package Dependencies

```
patrones.creacional.factory (Producto)
    ↓
    ├─→ patrones.creacional.builder (Pedido uses List<Producto>)
    ├─→ patrones.creacional.prototype (ProductoPrototype - separate hierarchy)
    ├─→ patrones.estructural.decorator (ProductoDecorador wraps Producto)
    ├─→ patrones.estructural.composite (ProductoItem extends ComponenteCatalogo)
    └─→ patrones.comportamiento.strategy (CarritoCompra uses List<Producto>)

patrones.creacional.builder (Pedido)
    ↓
    └─→ patrones.comportamiento.chain (ValidadorPedido validates Pedido)
    └─→ patrones.comportamiento.state (PedidoContext - separate from Pedido class)
```

## Common Issues and Solutions

**Issue: Class not found when running java Main**
- Ensure you're running `java Main` from the `src` directory
- Check that all .class files were generated during compilation
- Java uses package declaration to determine class locations

**Issue: Compilation errors with package declarations**
- Each .java file must have correct `package` declaration matching its directory structure
- Import statements must reference correct package paths
- Directory structure must match package structure

**Issue: UnsupportedEncodingException or garbled Spanish characters**
- Use `-encoding UTF-8` flag when compiling
- The codebase contains Spanish characters (á, é, í, ó, ú, ñ)
- Ensure terminal/console supports UTF-8 output

**Issue: javac command not found**
- Ensure JDK is installed (not just JRE)
- Add JDK bin directory to PATH environment variable
- Verify with `javac -version`

## Pattern Selection Guide

When extending this project, choose patterns based on the problem:

**Creational:**
- Use **Singleton** for single shared resource (database, config, registry)
- Use **Factory** when you need simple object creation without exposing instantiation logic
- Use **Builder** for complex objects with many optional parameters
- Use **Prototype** when object creation is expensive and you need variants of similar objects

**Structural:**
- Use **Decorator** to add responsibilities to objects dynamically without affecting other instances
- Use **Adapter** to make incompatible interfaces work together
- Use **Composite** to represent part-whole hierarchies and treat individual objects and compositions uniformly
- Use **Facade** to provide a simplified interface to a complex subsystem or group of interfaces
- Use **Proxy** to control access to objects, add lazy loading, or provide remote/virtual proxies

**Behavioral:**
- Use **Observer** for one-to-many notification/subscription systems
- Use **Strategy** when you have multiple algorithms for the same task and want to switch at runtime
- Use **Chain of Responsibility** for sequential validation or processing steps where order matters
- Use **Template Method** when you have an algorithm with invariant steps and some customizable steps
- Use **State** when an object's behavior changes based on its state and you have many state-dependent conditionals
- Use **Command** to encapsulate requests as objects, enabling undo/redo, queuing, and logging
- Use **Iterator** to provide a way to access elements of a collection sequentially without exposing internal structure

## Package Organization Rationale

The packages are organized by pattern **category** rather than by feature:
- `patrones.creacional.*` - Patterns that deal with object creation (how objects are instantiated)
- `patrones.estructural.*` - Patterns that deal with object composition (how objects are composed to form larger structures)
- `patrones.comportamiento.*` - Patterns that deal with object interaction (how objects communicate and distribute responsibility)

This organization:
- Makes it easy to find all implementations of a pattern category
- Clearly separates concerns by pattern type
- Facilitates learning by grouping related patterns
- Follows academic/educational best practices
- Mirrors the Gang of Four classification system

## Notes for Future Development

When extending this project:
1. All patterns follow standard Gang of Four implementations
2. Main.java uses hardcoded data for demonstration - no external dependencies
3. No database connection is actually established (DatabaseConnection is a simulation)
4. Shipping systems (DHL, FedEx, Correos) are simulated - no real API calls
5. All monetary values use double - suitable for demo, not production (use BigDecimal for production)
6. The project intentionally avoids frameworks to focus on pure Java patterns
7. When adding new classes, place them in the appropriate package:
   - Creational patterns: `src/patrones/creacional/<pattern_name>/`
   - Structural patterns: `src/patrones/estructural/<pattern_name>/`
   - Behavioral patterns: `src/patrones/comportamiento/<pattern_name>/`
8. Always add correct `package` declaration at top of file
9. Update Main.java imports when adding new classes that will be used in demos
10. Keep one pattern per package for clarity (e.g., don't mix Factory and Builder in same package)
11. Follow Java naming conventions: camelCase for methods/variables, PascalCase for classes
12. Consider adding Javadoc comments to all classes and methods for better documentation

## Optional Build Tools

While the project uses plain javac, you can optionally use build tools:

**Maven (pom.xml):**
```xml
<project>
    <modelVersion>4.0.0</modelVersion>
    <groupId>com.patrones</groupId>
    <artifactId>patrones-diseno</artifactId>
    <version>1.0-SNAPSHOT</version>

    <properties>
        <maven.compiler.source>8</maven.compiler.source>
        <maven.compiler.target>8</maven.compiler.target>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>
</project>
```

Then: `mvn clean compile` and `mvn exec:java -Dexec.mainClass="Main"`

**Gradle (build.gradle):**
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

Then: `gradle build` and `gradle run`

## Testing Suggestions

While this project doesn't include tests, you can easily add them with JUnit 5:

```java
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SingletonTest {
    @Test
    void testSingleton() {
        DatabaseConnection db1 = DatabaseConnection.getInstance();
        DatabaseConnection db2 = DatabaseConnection.getInstance();
        assertSame(db1, db2);
    }
}

class PrototypeTest {
    @Test
    void testPrototypeCloning() {
        RegistroPrototipos registro = RegistroPrototipos.getInstance();
        ProductoPrototype p1 = registro.obtenerPrototipo("laptop");
        ProductoPrototype p2 = registro.obtenerPrototipo("laptop");

        assertNotSame(p1, p2); // Different instances
        p1.setNombre("Gaming Laptop");
        assertNotEquals(p1.getNombre(), p2.getNombre()); // Independent modifications
    }
}

class StateTest {
    @Test
    void testStateTransitions() {
        PedidoContext pedido = new PedidoContext("TEST-001", 100.0);
        assertEquals("NUEVO", pedido.getEstado().getNombreEstado());

        pedido.avanzar();
        assertEquals("CONFIRMADO", pedido.getEstado().getNombreEstado());

        pedido.avanzar();
        assertEquals("ENVIADO", pedido.getEstado().getNombreEstado());
    }
}
```

Add JUnit dependency in Maven:
```xml
<dependency>
    <groupId>org.junit.jupiter</groupId>
    <artifactId>junit-jupiter</artifactId>
    <version>5.9.3</version>
    <scope>test</scope>
</dependency>
```
