# Documentación de los 4 Nuevos Patrones

Este documento complementa README_JAVA.md con detalles de los 4 patrones adicionales implementados.

## 9. Prototype (ProductoPrototype + RegistroPrototipos)

### Propósito
Especificar los tipos de objetos a crear mediante una instancia prototípica, y crear nuevos objetos copiando este prototipo.

### Estructura

```java
// Interfaz genérica
public interface Prototype<T> {
    T clonar();
}

// Implementación con deep cloning
public class ProductoPrototype implements Prototype<ProductoPrototype> {
    private String nombre;
    private double precio;
    private String categoria;
    private Map<String, String> especificaciones;

    // Constructor privado para clonación
    private ProductoPrototype(ProductoPrototype original) {
        this.nombre = original.nombre;
        this.precio = original.precio;
        this.categoria = original.categoria;
        // Deep copy del Map
        this.especificaciones = new HashMap<>(original.especificaciones);
    }

    @Override
    public ProductoPrototype clonar() {
        return new ProductoPrototype(this);
    }

    public void agregarEspecificacion(String clave, String valor) {
        this.especificaciones.put(clave, valor);
    }
}

// Registro Singleton de prototipos
public class RegistroPrototipos {
    private static RegistroPrototipos instance;
    private Map<String, ProductoPrototype> prototipos;

    private RegistroPrototipos() {
        prototipos = new HashMap<>();
        inicializarPrototipos();
    }

    public static synchronized RegistroPrototipos getInstance() {
        if (instance == null) {
            instance = new RegistroPrototipos();
        }
        return instance;
    }

    private void inicializarPrototipos() {
        // Prototipo de Laptop
        ProductoPrototype laptopBase = new ProductoPrototype("Laptop Base", 799.99, "Electrónicos");
        laptopBase.agregarEspecificacion("RAM", "8GB");
        laptopBase.agregarEspecificacion("Almacenamiento", "256GB SSD");
        laptopBase.agregarEspecificacion("Procesador", "Intel i5");
        prototipos.put("laptop", laptopBase);

        // Más prototipos...
    }

    public ProductoPrototype obtenerPrototipo(String tipo) {
        ProductoPrototype prototipo = prototipos.get(tipo);
        if (prototipo != null) {
            return prototipo.clonar();
        }
        throw new IllegalArgumentException("Prototipo no encontrado: " + tipo);
    }
}
```

### Características
- Interfaz genérica `Prototype<T>` con método `clonar()`
- Deep cloning usando copy constructor
- Registro centralizado mediante Singleton
- Clonación independiente (modificaciones no afectan al original)

### Uso en Main.java

```java
RegistroPrototipos registro = RegistroPrototipos.getInstance();

// Clonar y personalizar
ProductoPrototype laptop1 = registro.obtenerPrototipo("laptop");
laptop1.setNombre("Laptop Gaming");
laptop1.setPrecio(1299.99);
laptop1.agregarEspecificacion("RAM", "16GB");
laptop1.agregarEspecificacion("GPU", "NVIDIA RTX 3060");

ProductoPrototype laptop2 = registro.obtenerPrototipo("laptop");
laptop2.setNombre("Laptop Oficina");
laptop2.setPrecio(899.99);

// Son instancias independientes
System.out.println("¿Son el mismo objeto? " + (laptop1 == laptop2)); // false
```

### Cuándo Usar
- Cuando las clases a instanciar se especifican en tiempo de ejecución
- Para evitar construir jerarquías de fábricas paralelas a las jerarquías de productos
- Cuando las instancias de una clase pueden tener una de pocas combinaciones de estado
- Cuando el costo de crear un objeto es alto (DB, red, cálculos pesados)

---

## 10. Composite (ComponenteCatalogo)

### Propósito
Componer objetos en estructuras de árbol para representar jerarquías parte-todo. Permite a los clientes tratar objetos individuales y composiciones de manera uniforme.

### Estructura

```java
// Componente base
public abstract class ComponenteCatalogo {
    protected String nombre;
    protected double precio;

    public abstract void mostrarDetalle(int nivel);
    public abstract double getPrecioTotal();

    // Operaciones por defecto para gestionar hijos
    public void agregar(ComponenteCatalogo componente) {
        throw new UnsupportedOperationException("Operación no soportada");
    }

    public void remover(ComponenteCatalogo componente) {
        throw new UnsupportedOperationException("Operación no soportada");
    }
}

// Hoja (Leaf)
public class ProductoItem extends ComponenteCatalogo {
    private String descripcion;

    @Override
    public void mostrarDetalle(int nivel) {
        String indent = obtenerIndentacion(nivel);
        System.out.printf("%s[Producto] %s - $%.2f\n", indent, nombre, precio);
    }

    @Override
    public double getPrecioTotal() {
        return precio;
    }
}

// Composite - Categoría
public class Categoria extends ComponenteCatalogo {
    private List<ComponenteCatalogo> hijos;

    public Categoria(String nombre) {
        super(nombre, 0.0);
        this.hijos = new ArrayList<>();
    }

    @Override
    public void agregar(ComponenteCatalogo componente) {
        hijos.add(componente);
    }

    @Override
    public void mostrarDetalle(int nivel) {
        String indent = obtenerIndentacion(nivel);
        System.out.println(indent + "[Categoría] " + nombre +
                          " (Total: $" + String.format("%.2f", getPrecioTotal()) + ")");
        for (ComponenteCatalogo hijo : hijos) {
            hijo.mostrarDetalle(nivel + 1);
        }
    }

    @Override
    public double getPrecioTotal() {
        double total = 0.0;
        for (ComponenteCatalogo hijo : hijos) {
            total += hijo.getPrecioTotal();
        }
        return total;
    }
}

// Composite - Paquete con descuento
public class PaqueteProductos extends ComponenteCatalogo {
    private List<ComponenteCatalogo> productos;
    private double porcentajeDescuento;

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
}
```

### Características
- Componente base: `ComponenteCatalogo` (abstracto)
- Hoja: `ProductoItem` (productos individuales)
- Composite: `Categoria` (contiene productos y subcategorías)
- Composite especializado: `PaqueteProductos` (con descuento automático)
- Tratamiento uniforme de hojas y composites

### Uso en Main.java

```java
// Crear categorías jerárquicas
Categoria electronica = new Categoria("Electrónica");
Categoria computadoras = new Categoria("Computadoras");
Categoria accesorios = new Categoria("Accesorios");

// Agregar productos
computadoras.agregar(new ProductoItem("MacBook Pro", 1499.99, "Laptop profesional"));
computadoras.agregar(new ProductoItem("Dell XPS", 1299.99, "Laptop ultraligera"));

accesorios.agregar(new ProductoItem("Mouse Logitech", 29.99, "Mouse inalámbrico"));

// Crear jerarquía
electronica.agregar(computadoras);
electronica.agregar(accesorios);

// Mostrar estructura completa
electronica.mostrarDetalle(0);

// Crear paquete con descuento
PaqueteProductos paqueteGamer = new PaqueteProductos("Paquete Gamer", 15.0);
paqueteGamer.agregar(new ProductoItem("Laptop Gaming", 1299.99, "Alto rendimiento"));
paqueteGamer.agregar(new ProductoItem("Mouse Gaming", 59.99, "12000 DPI"));
paqueteGamer.agregar(new ProductoItem("Auriculares", 79.99, "Sonido 7.1"));
```

### Cuándo Usar
- Para representar jerarquías parte-todo de objetos
- Cuando quieres que los clientes ignoren la diferencia entre composiciones de objetos y objetos individuales
- Para crear estructuras de árbol recursivas

---

## 11. Template Method (ProcesadorPedido)

### Propósito
Definir el esqueleto de un algoritmo en una operación, postergando algunos pasos a las subclases. Permite que las subclases redefinan ciertos pasos de un algoritmo sin cambiar su estructura.

### Estructura

```java
// Clase abstracta con template method
public abstract class ProcesadorPedido {

    // Template Method - final para evitar override
    public final void procesarPedido(String numeroPedido, double monto) {
        System.out.println("\n=== PROCESANDO PEDIDO " + numeroPedido + " ===");

        verificarInventario();
        calcularCostos(monto);
        procesarPago(monto);

        // Hook method
        if (requiereVerificacionAdicional()) {
            verificacionAdicional();
        }

        prepararEnvio();
        notificarCliente(numeroPedido);
        registrarOperacion(numeroPedido, monto);

        System.out.println("=== PEDIDO " + numeroPedido + " COMPLETADO ===\n");
    }

    // Pasos abstractos - deben ser implementados
    protected abstract void calcularCostos(double monto);
    protected abstract void prepararEnvio();
    protected abstract void notificarCliente(String numeroPedido);

    // Pasos con implementación por defecto
    protected void verificarInventario() {
        System.out.println("[1] Verificando inventario disponible...");
        System.out.println("    ✓ Inventario verificado");
    }

    protected void procesarPago(double monto) {
        System.out.printf("[2] Procesando pago de $%.2f...\n", monto);
        System.out.println("    ✓ Pago procesado exitosamente");
    }

    // Hook method - puede ser sobrescrito opcionalmente
    protected boolean requiereVerificacionAdicional() {
        return false;
    }

    protected void verificacionAdicional() {
        System.out.println("[3b] Realizando verificación adicional...");
    }
}

// Implementación concreta - Nacional
public class ProcesadorPedidoNacional extends ProcesadorPedido {
    @Override
    protected void calcularCostos(double monto) {
        System.out.println("[3] Calculando costos para pedido NACIONAL...");
        double impuesto = monto * 0.16; // IVA 16%
        double envio = 5.00;
        double total = monto + impuesto + envio;
        System.out.printf("    ✓ Total: $%.2f\n", total);
    }

    @Override
    protected void prepararEnvio() {
        System.out.println("[4] Preparando envío NACIONAL...");
        System.out.println("    - Tiempo estimado: 3-5 días hábiles");
    }

    @Override
    protected void notificarCliente(String numeroPedido) {
        System.out.println("[5] Notificando al cliente (Nacional)...");
        System.out.println("    ✓ Email y SMS enviados");
    }
}

// Implementación concreta - Internacional
public class ProcesadorPedidoInternacional extends ProcesadorPedido {
    @Override
    protected void calcularCostos(double monto) {
        System.out.println("[3] Calculando costos para pedido INTERNACIONAL...");
        double impuesto = monto * 0.16;
        double aranceles = monto * 0.10;
        double envio = 25.00;
        double seguro = monto * 0.02;
        double total = monto + impuesto + aranceles + envio + seguro;
        System.out.printf("    ✓ Total: $%.2f\n", total);
    }

    @Override
    protected void prepararEnvio() {
        System.out.println("[4] Preparando envío INTERNACIONAL...");
        System.out.println("    - Documentación aduanera");
        System.out.println("    - Tiempo estimado: 7-15 días hábiles");
    }

    @Override
    protected void notificarCliente(String numeroPedido) {
        System.out.println("[5] Notificando al cliente (Internacional)...");
        System.out.println("    ✓ Email con instrucciones aduaneras");
    }

    // Override hook method
    @Override
    protected boolean requiereVerificacionAdicional() {
        return true; // Pedidos internacionales requieren verificación extra
    }

    @Override
    protected void verificacionAdicional() {
        System.out.println("[3b] Verificación adicional internacional...");
        System.out.println("    - Validando dirección internacional");
        System.out.println("    - Verificando restricciones de productos");
    }
}
```

### Características
- Template method marcado como `final` para prevenir override
- Pasos abstractos que deben ser implementados
- Pasos con implementación por defecto que pueden ser sobrescritos
- Hook methods para puntos de extensión opcionales
- Inversión de control (Hollywood Principle: "Don't call us, we'll call you")

### Uso en Main.java

```java
// Procesar pedido nacional
ProcesadorPedido procesadorNacional = new ProcesadorPedidoNacional();
procesadorNacional.procesarPedido("ORD-001-NAC", 500.00);

// Procesar pedido internacional
ProcesadorPedido procesadorInternacional = new ProcesadorPedidoInternacional();
procesadorInternacional.procesarPedido("ORD-002-INT", 750.00);

// Procesar pedido express
ProcesadorPedido procesadorExpress = new ProcesadorPedidoExpress();
procesadorExpress.procesarPedido("ORD-003-EXP", 300.00);
```

### Cuándo Usar
- Para implementar las partes invariantes de un algoritmo una vez y dejar las partes variantes a las subclases
- Cuando el comportamiento común debe ser factorizado y localizado en una clase común
- Para controlar extensiones de subclases (template method llama a hook operations en puntos específicos)

---

## 12. State (EstadoPedido + PedidoContext)

### Propósito
Permitir que un objeto altere su comportamiento cuando su estado interno cambia. El objeto parecerá cambiar su clase.

### Estructura

```java
// Interfaz de Estado
public interface EstadoPedido {
    void siguiente(PedidoContext pedido);
    void anterior(PedidoContext pedido);
    void cancelar(PedidoContext pedido);
    void mostrarEstado();
    String getNombreEstado();
}

// Contexto
public class PedidoContext {
    private EstadoPedido estadoActual;
    private String numeroPedido;
    private double monto;

    public PedidoContext(String numeroPedido, double monto) {
        this.numeroPedido = numeroPedido;
        this.monto = monto;
        this.estadoActual = new EstadoNuevo(); // Estado inicial
    }

    public void setEstado(EstadoPedido estado) {
        this.estadoActual = estado;
    }

    // Delegar operaciones al estado actual
    public void avanzar() {
        estadoActual.siguiente(this);
    }

    public void retroceder() {
        estadoActual.anterior(this);
    }

    public void cancelar() {
        estadoActual.cancelar(this);
    }
}

// Estado Concreto - Nuevo
public class EstadoNuevo implements EstadoPedido {
    @Override
    public void siguiente(PedidoContext pedido) {
        System.out.println("✓ Pedido confirmado y en proceso de pago");
        pedido.setEstado(new EstadoConfirmado());
    }

    @Override
    public void anterior(PedidoContext pedido) {
        System.out.println("⚠ El pedido ya está en el estado inicial");
    }

    @Override
    public void cancelar(PedidoContext pedido) {
        System.out.println("✓ Pedido cancelado desde estado Nuevo");
        pedido.setEstado(new EstadoCancelado());
    }

    @Override
    public void mostrarEstado() {
        System.out.println("🆕 NUEVO - Pedido recibido, pendiente de confirmación");
    }

    @Override
    public String getNombreEstado() {
        return "NUEVO";
    }
}

// Estado Concreto - Confirmado
public class EstadoConfirmado implements EstadoPedido {
    @Override
    public void siguiente(PedidoContext pedido) {
        System.out.println("✓ Pedido enviado al almacén para preparación");
        pedido.setEstado(new EstadoEnviado());
    }

    @Override
    public void anterior(PedidoContext pedido) {
        System.out.println("↩ Pedido devuelto a estado Nuevo");
        pedido.setEstado(new EstadoNuevo());
    }

    @Override
    public void cancelar(PedidoContext pedido) {
        System.out.println("✓ Pedido cancelado. Procesando reembolso...");
        pedido.setEstado(new EstadoCancelado());
    }
}

// Estado Concreto - Enviado
public class EstadoEnviado implements EstadoPedido {
    @Override
    public void siguiente(PedidoContext pedido) {
        System.out.println("✓ Pedido entregado al cliente");
        pedido.setEstado(new EstadoEntregado());
    }

    @Override
    public void cancelar(PedidoContext pedido) {
        System.out.println("⚠ No se puede cancelar un pedido en tránsito");
    }
}

// Estados terminales: EstadoEntregado, EstadoCancelado
```

### Características
- Contexto delega comportamiento al estado actual
- Estados encapsulan comportamiento específico de cada estado
- Transiciones de estado manejadas por los propios estados
- Fácil agregar nuevos estados sin modificar contexto
- Máquina de estados explícita en código

### Diagrama de Transiciones

```
[Nuevo] --avanzar()--> [Confirmado] --avanzar()--> [Enviado] --avanzar()--> [Entregado]
   |                        |
   |--cancelar()-->    --cancelar()-->  [Cancelado]
```

### Uso en Main.java

```java
// Crear pedido (estado inicial: Nuevo)
PedidoContext pedido = new PedidoContext("ORD-STATE-001", 899.99);
pedido.mostrarEstado();

// Flujo normal
pedido.avanzar(); // Nuevo → Confirmado
pedido.mostrarEstado();

pedido.avanzar(); // Confirmado → Enviado
pedido.mostrarEstado();

pedido.avanzar(); // Enviado → Entregado
pedido.mostrarEstado();

// Flujo de cancelación
PedidoContext pedido2 = new PedidoContext("ORD-STATE-002", 450.00);
pedido2.avanzar(); // Nuevo → Confirmado
pedido2.cancelar(); // Confirmado → Cancelado
```

### Cuándo Usar
- Cuando el comportamiento de un objeto depende de su estado y debe cambiar en tiempo de ejecución
- Cuando las operaciones tienen condicionales grandes que dependen del estado del objeto
- Para hacer transiciones de estado explícitas
- Cuando varios objetos relacionados deben cambiar de estado de forma coordinada

---

## Comparación de Nuevos Patrones

| Patrón | Categoría | Propósito Principal | Complejidad |
|--------|-----------|---------------------|-------------|
| Prototype | Creacional | Crear objetos por clonación | Media |
| Composite | Estructural | Jerarquías parte-todo | Media-Alta |
| Template Method | Comportamiento | Esqueleto de algoritmo | Baja-Media |
| State | Comportamiento | Comportamiento basado en estado | Media |

## Beneficios de los Nuevos Patrones

### Prototype
- ✅ Evita subclases innecesarias de creadores
- ✅ Esconde complejidad de creación
- ✅ Permite agregar/eliminar productos en runtime
- ⚠️ Clonar objetos con referencias circulares puede ser difícil

### Composite
- ✅ Define jerarquías de objetos primitivos y compuestos
- ✅ Facilita agregar nuevos tipos de componentes
- ✅ Simplifica el código cliente
- ⚠️ Puede hacer el diseño demasiado general

### Template Method
- ✅ Reutiliza código evitando duplicación
- ✅ Inversión de control
- ✅ Permite variaciones controladas
- ⚠️ Cada variación requiere una nueva subclase

### State
- ✅ Localiza comportamiento específico del estado
- ✅ Hace explícitas las transiciones de estado
- ✅ Los objetos State pueden ser compartidos
- ⚠️ Aumenta el número de clases

---

**Documento generado**: Octubre 2025
**Versión del proyecto**: 2.0 (12 patrones)
