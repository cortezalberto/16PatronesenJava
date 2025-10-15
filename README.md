# Patrones de Diseño en Java

Proyecto educacional que demuestra **16 patrones de diseño Gang of Four** en Java en un contexto de comercio electrónico.

## 🎯 Patrones Implementados

### Patrones Creacionales (4)
- ✅ **Singleton**: Instancia única de conexión a base de datos
- ✅ **Factory**: Creación de productos (Libro y Electronico)
- ✅ **Builder**: Construcción de pedidos complejos con opciones personalizables
- ✅ **Prototype**: Clonación de productos para crear variantes personalizadas

### Patrones Estructurales (5)
- ✅ **Decorator**: Agregar funcionalidades a productos (envoltura, seguro, garantía)
- ✅ **Adapter**: Integración de múltiples sistemas de envío con interfaz unificada
- ✅ **Composite**: Gestión jerárquica de categorías y paquetes de productos
- ✅ **Facade**: Simplificación de operaciones de compra complejas
- ✅ **Proxy**: Control de acceso a productos premium con lazy loading

### Patrones de Comportamiento (7)
- ✅ **Observer**: Notificaciones a clientes suscritos
- ✅ **Strategy**: Múltiples estrategias de pago intercambiables
- ✅ **Chain of Responsibility**: Validación de pedidos en cadena
- ✅ **Template Method**: Procesamiento de pedidos con flujo personalizable
- ✅ **State**: Gestión de estados del pedido con transiciones válidas
- ✅ **Command**: Sistema de descuentos con undo/redo
- ✅ **Iterator**: Navegación flexible de catálogos con múltiples filtros

## 🚀 Inicio Rápido

### Requisitos
- Java JDK 8 o superior
- No requiere dependencias externas

### Compilación

```bash
cd src
find . -name "*.java" > sources.txt
javac -encoding UTF-8 @sources.txt
```

En Windows PowerShell:

```powershell
cd src
Get-ChildItem -Recurse -Filter *.java | Select-Object -ExpandProperty FullName | Out-File -Encoding utf8 sources.txt
javac -encoding UTF-8 @sources.txt
```

### Ejecución

```bash
cd src
java Main
```

## 📁 Estructura del Proyecto

```
patronesJava8-main/
├── src/
│   ├── Main.java                          # Demostración de los 16 patrones
│   └── patrones/
│       ├── creacional/
│       │   ├── singleton/                 # Patrón Singleton
│       │   ├── factory/                   # Patrón Factory
│       │   ├── builder/                   # Patrón Builder
│       │   └── prototype/                 # Patrón Prototype
│       ├── estructural/
│       │   ├── decorator/                 # Patrón Decorator
│       │   ├── adapter/                   # Patrón Adapter
│       │   ├── composite/                 # Patrón Composite
│       │   ├── facade/                    # Patrón Facade
│       │   └── proxy/                     # Patrón Proxy
│       └── comportamiento/
│           ├── observer/                  # Patrón Observer
│           ├── strategy/                  # Patrón Strategy
│           ├── chain/                     # Patrón Chain of Responsibility
│           ├── template/                  # Patrón Template Method
│           ├── state/                     # Patrón State
│           ├── command/                   # Patrón Command
│           └── iterator/                  # Patrón Iterator
├── README.md                              # Este archivo
├── README_JAVA.md                         # Documentación detallada
├── CLAUDE.md                              # Guía para Claude Code
├── HISTORIAS_USUARIOS.md                  # User stories completas
├── diagrama_clases.puml                   # Diagrama UML de clases
└── diagrama_secuencia.puml                # Diagrama UML de secuencia
```

## 📚 Documentación

- **[README_JAVA.md](README_JAVA.md)**: Documentación completa con ejemplos de código y explicaciones detalladas
- **[CLAUDE.md](CLAUDE.md)**: Guía de arquitectura y comandos comunes para Claude Code
- **[HISTORIAS_USUARIOS.md](HISTORIAS_USUARIOS.md)**: Historias de usuario detalladas para todos los patrones

## 🎓 Características del Proyecto

- ✨ Implementación pura en Java 8+ (sin frameworks externos)
- 📦 68 archivos Java organizados por tipo de patrón
- 🎯 Cada patrón con implementación completa y funcional
- 💡 Código educativo con comentarios claros
- 🌐 Soporte UTF-8 para caracteres especiales
- 📋 Convenciones Java estándar (camelCase, interfaces, clases abstractas)

## 🏗️ Arquitectura

El proyecto está organizado por **categoría de patrón** siguiendo la clasificación Gang of Four:

- `patrones.creacional.*` - Creación de objetos
- `patrones.estructural.*` - Composición de objetos
- `patrones.comportamiento.*` - Interacción entre objetos

## 💻 Ejemplos de Uso

```java
// Singleton - Conexión única a BD
DatabaseConnection db = DatabaseConnection.getInstance();

// Factory - Crear productos
Libro libro = ProductoFactory.crearLibro("Don Quijote", 19.99, "Cervantes");

// Prototype - Clonar y personalizar productos
RegistroPrototipos registro = RegistroPrototipos.getInstance();
ProductoPrototype laptop = registro.obtenerPrototipo("laptop");
laptop.setNombre("Laptop Gaming");
laptop.setPrecio(1299.99);

// Composite - Categorías y paquetes
Categoria electronica = new Categoria("Electrónica");
electronica.agregar(new ProductoItem("MacBook Pro", 1499.99, "Laptop profesional"));
PaqueteProductos paquete = new PaqueteProductos("Paquete Gamer", 15.0); // 15% descuento

// Facade - Simplificar compra completa
TiendaFacade tienda = new TiendaFacade("MegaStore");
PedidoContext pedido = tienda.realizarCompraCompleta(
    "electronico", "Samsung S24", 899.99, "Calle Mayor 789", "4532-9876-5432-1098"
);

// Proxy - Control de acceso a productos premium
ProductoPremiumProxy curso = new ProductoPremiumProxy(
    "Curso Java Avanzado", 199.99, "Videos HD", true, "premium"
);
curso.descargarContenidoDigital();

// Observer - Notificaciones
Tienda tienda = new Tienda("TechStore");
Cliente cliente = new Cliente("Juan");
tienda.suscribir(cliente);
tienda.nuevaOferta("50% descuento");

// Strategy - Métodos de pago
CarritoCompra carrito = new CarritoCompra();
carrito.agregarProducto(libro);
carrito.setEstrategiaPago(new PagoTarjeta("4532-1234-5678-9012"));
carrito.checkout();

// Template Method - Procesamiento de pedidos
ProcesadorPedido procesador = new ProcesadorPedidoNacional();
procesador.procesarPedido("ORD-001", 500.00);

// State - Gestión de estados
PedidoContext pedidoState = new PedidoContext("ORD-001", 899.99);
pedidoState.avanzar(); // Nuevo → Confirmado
pedidoState.avanzar(); // Confirmado → Enviado

// Command - Sistema de descuentos con undo/redo
CarritoCompraCommand carrito = new CarritoCompraCommand();
GestorPromociones gestor = new GestorPromociones();
Command descuento = new AplicarDescuentoPorcentajeCommand(carrito, 10, "Black Friday");
gestor.ejecutarComando(descuento);
gestor.deshacer(); // Deshacer descuento

// Iterator - Navegación de catálogo con filtros
Catalogo catalogo = new Catalogo("Tecnología 2025");
Iterator<ItemCatalogo> iteradorStock = catalogo.crearIteratorEnStock();
while (iteradorStock.hasNext()) {
    ItemCatalogo item = iteradorStock.next();
    item.mostrarInfo();
}
```

## 📊 Salida del Programa

Al ejecutar `java Main`, verás una demostración completa de todos los patrones:

```
=====================================================
DEMOSTRACIÓN DE 16 PATRONES DE DISEÑO EN JAVA
=====================================================

>>> 1. PATRÓN SINGLETON <<<
Conexión a BD creada: mysql://localhost:3306/midb
¿Son la misma instancia? true

>>> 2. PATRÓN FACTORY <<<
Libro: Cien Años de Soledad | Autor: Gabriel García Márquez | Precio: $25.99

>>> 3. PATRÓN OBSERVER <<<
Cliente Juan Pérez recibió notificación: Nueva oferta: 50% descuento en laptops

>>> 4. PATRÓN STRATEGY <<<
Pagando $925.98 con tarjeta terminada en 9012

>>> 5. PATRÓN DECORATOR <<<
Electrónico: iPad Pro | Garantía: 12 meses | Precio: $799.99
  + Envoltura de regalo ($3.5)

>>> 6. PATRÓN BUILDER <<<
Pedido simple con dirección: Calle Principal 123, Madrid

>>> 7. PATRÓN CHAIN OF RESPONSIBILITY <<<
[OK][OK][OK] PEDIDO VALIDADO EXITOSAMENTE [OK][OK][OK]

>>> 8. PATRÓN ADAPTER <<<
DHL: Paquete enviado a Madrid, España (peso: 2.5 kg)

>>> 9. PATRÓN PROTOTYPE <<<
Producto clonado: Laptop Gaming - $1299.99

>>> 10. PATRÓN COMPOSITE <<<
[Categoría] Electrónica (Total: $2919.96)
  [Producto] MacBook Pro - $1499.99

>>> 11. PATRÓN TEMPLATE METHOD <<<
=== PROCESANDO PEDIDO ORD-001-NAC ===
[3] Calculando costos para pedido NACIONAL...

>>> 12. PATRÓN STATE <<<
Pedido ORD-STATE-001: 🆕 NUEVO - Pedido recibido, pendiente de confirmación
✓ Pedido confirmado y en proceso de pago

>>> 13. PATRÓN FACADE <<<
=== PROCESANDO COMPRA EN MegaStore Online ===
[1/5] Creando producto...
✓ Producto creado: Samsung Galaxy S24

>>> 14. PATRÓN PROXY <<<
🔒 ACCESO DENEGADO
Debe iniciar sesión para ver productos premium

>>> 15. PATRÓN COMMAND <<<
✓ Descuento del 10.0% aplicado (Cliente frecuente)
⟲ Comando deshecho: Aplicar descuento del 10.0%

>>> 16. PATRÓN ITERATOR <<<
--- Filtrar por categoría: Laptops ---
MacBook Pro M3    $1999.99  [Laptops] ★★★★★ ✓ En stock

=====================================================
FIN DE LA DEMOSTRACIÓN - 16 PATRONES IMPLEMENTADOS
=====================================================

PATRONES IMPLEMENTADOS:
Creacionales (4): Singleton, Factory, Builder, Prototype
Estructurales (5): Decorator, Adapter, Composite, Facade, Proxy
Comportamiento (7): Observer, Strategy, Chain, Template, State, Command, Iterator
```

## 📖 Conceptos Implementados

- **Clases Abstractas**: Para definir contratos parciales
- **Interfaces**: Para definir contratos completos
- **Singleton Thread-Safe**: Usando `synchronized`
- **Static Inner Class**: PedidoBuilder dentro de Pedido
- **Fluent Interface**: Métodos que retornan `this`
- **Generics**: Colecciones tipadas y interfaces genéricas (`Prototype<T>`)
- **Polimorfismo**: Uso extensivo de herencia e interfaces
- **Encapsulación**: Constructores privados, campos protected/private
- **Template Method**: Algoritmo con pasos `final`, `abstract` y hooks
- **State Pattern**: Delegación de comportamiento al estado actual
- **Deep Cloning**: Copia profunda de objetos con copy constructor
- **Composite Pattern**: Estructura de árbol para jerarquías parte-todo

## 🎯 Casos de Uso Demostrados

### Patrones Creacionales
1. **Singleton**: Conexión única compartida a base de datos
2. **Factory**: Creación de libros y electrónicos sin exponer lógica
3. **Builder**: Pedidos simples y complejos con múltiples opciones
4. **Prototype**: Clonar productos base y crear variantes personalizadas

### Patrones Estructurales
5. **Decorator**: Envoltura de regalo (+$3.50), seguro (+10%), garantía extendida
6. **Adapter**: Integración DHL (kg), FedEx (lbs), Correos (gramos)
7. **Composite**: Categorías jerárquicas y paquetes con descuento automático
8. **Facade**: Compra completa coordinando Factory + Builder + Chain + Strategy + State
9. **Proxy**: Control de acceso a cursos premium con autenticación y lazy loading

### Patrones de Comportamiento
10. **Observer**: Sistema de notificaciones de ofertas a clientes suscritos
11. **Strategy**: Pago con tarjeta, efectivo (5% desc), PayPal
12. **Chain**: Validación de stock → dirección → monto ($10-$5000) → pago
13. **Template**: Procesamiento nacional/internacional/express con flujo consistente
14. **State**: Ciclo de vida del pedido (Nuevo → Confirmado → Enviado → Entregado)
15. **Command**: Aplicar/deshacer descuentos con historial completo y audit trail
16. **Iterator**: Navegación de catálogo con 5 filtros (categoría, stock, precio, popularidad)

## 🔧 Desarrollo

### Compilar todo el proyecto
```bash
cd src
find . -name "*.java" > sources.txt
javac -encoding UTF-8 @sources.txt
```

### Limpiar archivos compilados
```bash
cd src
find . -name "*.class" -delete
rm sources.txt
```

### Ejecutar demostración
```bash
cd src
java Main
```

## 🧪 Testing (Opcional)

Puedes agregar pruebas con JUnit 5:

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
    void testIndependentClones() {
        RegistroPrototipos registro = RegistroPrototipos.getInstance();
        ProductoPrototype p1 = registro.obtenerPrototipo("laptop");
        ProductoPrototype p2 = registro.obtenerPrototipo("laptop");

        assertNotSame(p1, p2);
        p1.setNombre("Gaming");
        assertNotEquals(p1.getNombre(), p2.getNombre());
    }
}

class StateTest {
    @Test
    void testStateTransitions() {
        PedidoContext pedido = new PedidoContext("TEST-001", 100.0);
        assertEquals("NUEVO", pedido.getEstado().getNombreEstado());

        pedido.avanzar();
        assertEquals("CONFIRMADO", pedido.getEstado().getNombreEstado());
    }
}
```

## 📦 Build Tools (Opcional)

### Maven

Crear `pom.xml`:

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

    <dependencies>
        <dependency>
            <groupId>org.junit.jupiter</groupId>
            <artifactId>junit-jupiter</artifactId>
            <version>5.9.3</version>
            <scope>test</scope>
        </dependency>
    </dependencies>
</project>
```

Luego: `mvn clean compile` y `mvn exec:java -Dexec.mainClass="Main"`

### Gradle

Crear `build.gradle`:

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

Luego: `gradle build` y `gradle run`

## 📈 Estadísticas

- **Total de archivos**: 68 clases Java
- **Líneas de código**: ~3,500 líneas
- **Patrones**: 16 patrones Gang of Four
- **Patrones Creacionales**: 4 (Singleton, Factory, Builder, Prototype)
- **Patrones Estructurales**: 5 (Decorator, Adapter, Composite, Facade, Proxy)
- **Patrones de Comportamiento**: 7 (Observer, Strategy, Chain, Template, State, Command, Iterator)
- **Cobertura**: 100% de funcionalidad demostrada

## 🆕 Últimos Patrones Añadidos

### Facade Pattern (Estructural)
- Simplifica operaciones de compra complejas
- Coordina 5+ subsistemas (Factory, Builder, Chain, Strategy, State)
- Interfaz unificada para proceso end-to-end
- **Caso de uso**: Simplificar flujo de compra para clientes externos

### Proxy Pattern (Estructural)
- Control de acceso a productos premium
- Lazy loading: carga objeto real solo cuando es necesario
- Verificación de autenticación y nivel de suscripción
- **Caso de uso**: Controlar acceso a contenido digital (cursos, certificados)

### Command Pattern (Comportamiento)
- Encapsula descuentos como objetos ejecutables
- Soporte completo de undo/redo
- Historial de comandos para auditoría
- **Caso de uso**: Gestión de promociones con capacidad de reversión

### Iterator Pattern (Comportamiento)
- 5 iteradores especializados para navegación
- Filtrado por categoría, stock, precio, popularidad
- Oculta estructura interna de la colección
- **Caso de uso**: Búsqueda y filtrado flexible de productos

## 🤝 Contribuciones

Este es un proyecto educacional. Las contribuciones son bienvenidas siguiendo las convenciones de Java y manteniendo la claridad del código.

## 📝 Próximos Pasos

1. ✅ Implementar 16 patrones Gang of Four - **Completado**
2. ✅ Documentación completa - **Completado**
3. ⏳ Agregar pruebas unitarias con JUnit 5
4. ⏳ Agregar Javadoc a todas las clases
5. ⏳ Configurar Maven/Gradle
6. ⏳ Crear API REST con Spring Boot
7. ⏳ Integrar persistencia con JPA/Hibernate
8. ⏳ Agregar patrones adicionales (Mediator, Memento, Visitor, Interpreter)

## 📚 Recursos de Aprendizaje

- **Gang of Four**: "Design Patterns: Elements of Reusable Object-Oriented Software"
- **Head First Design Patterns**: Libro muy didáctico
- **Refactoring Guru**: https://refactoring.guru/design-patterns/java
- **Java Design Patterns**: https://java-design-patterns.com/
- **Source Making**: https://sourcemaking.com/design_patterns

## 🎓 Aplicaciones y Extensiones

Este proyecto puede ser extendido para:
- Implementar patrones adicionales Gang of Four (Mediator, Memento, Visitor, Interpreter, Flyweight, Bridge)
- Agregar persistencia con JPA/Hibernate
- Crear una API REST con Spring Boot
- Implementar pruebas unitarias con JUnit 5
- Agregar documentación Javadoc completa
- Implementar patrones arquitectónicos (MVC, MVVM, Hexagonal)

## 📄 Licencia

Proyecto educacional de código abierto para el aprendizaje de patrones de diseño.

---

**Desarrollado con fines educativos** - Diciembre 2025

**Stack**: Java 8+ | Sin frameworks | 16 Design Patterns | Gang of Four

**Patrones**: Singleton • Factory • Builder • Prototype • Decorator • Adapter • Composite • Facade • Proxy • Observer • Strategy • Chain • Template • State • Command • Iterator
