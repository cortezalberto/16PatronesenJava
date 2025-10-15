package patrones.estructural.proxy;

/**
 * Proxy - Controla el acceso al objeto real
 * Proporciona lazy loading y control de acceso
 */
public class ProductoPremiumProxy implements ProductoPremium {
    private ProductoPremiumReal productoReal;
    private String nombre;
    private double precio;
    private String contenidoDigital;
    private boolean usuarioAutenticado;
    private String tipoSuscripcion;

    public ProductoPremiumProxy(String nombre, double precio, String contenidoDigital,
                                boolean usuarioAutenticado, String tipoSuscripcion) {
        this.nombre = nombre;
        this.precio = precio;
        this.contenidoDigital = contenidoDigital;
        this.usuarioAutenticado = usuarioAutenticado;
        this.tipoSuscripcion = tipoSuscripcion;
        // NO creamos el objeto real aquí - lazy loading
    }

    /**
     * Lazy loading - solo crea el objeto real cuando es necesario
     */
    private ProductoPremiumReal getProductoReal() {
        if (productoReal == null) {
            productoReal = new ProductoPremiumReal(nombre, precio, contenidoDigital);
        }
        return productoReal;
    }

    /**
     * Control de acceso - verifica permisos antes de mostrar detalles
     */
    @Override
    public void mostrarDetalles() {
        if (!usuarioAutenticado) {
            System.out.println("🔒 ACCESO DENEGADO");
            System.out.println("Debe iniciar sesión para ver productos premium");
            System.out.println("Nombre: " + nombre + " (vista limitada)");
            System.out.println("Precio: $" + precio);
            return;
        }

        // Usuario autenticado - delegar al objeto real
        getProductoReal().mostrarDetalles();
    }

    @Override
    public double getPrecio() {
        return precio; // Información pública - no requiere objeto real
    }

    @Override
    public String getNombre() {
        return nombre; // Información pública - no requiere objeto real
    }

    /**
     * Control de acceso estricto - requiere suscripción premium
     */
    @Override
    public void descargarContenidoDigital() {
        if (!usuarioAutenticado) {
            System.out.println("🔒 ACCESO DENEGADO");
            System.out.println("Debe iniciar sesión para descargar contenido");
            return;
        }

        if (!tipoSuscripcion.equals("premium") && !tipoSuscripcion.equals("vip")) {
            System.out.println("🔒 ACCESO DENEGADO");
            System.out.println("Requiere suscripción Premium o VIP");
            System.out.println("Su suscripción actual: " + tipoSuscripcion);
            System.out.println("💡 Actualice su suscripción para acceder a contenido digital");
            return;
        }

        // Usuario con permisos adecuados - delegar al objeto real
        getProductoReal().descargarContenidoDigital();
    }

    /**
     * Métodos adicionales del proxy
     */
    public void actualizarAutenticacion(boolean autenticado) {
        this.usuarioAutenticado = autenticado;
        System.out.println("🔐 Estado de autenticación actualizado: " +
            (autenticado ? "Autenticado" : "No autenticado"));
    }

    public void actualizarSuscripcion(String tipoSuscripcion) {
        this.tipoSuscripcion = tipoSuscripcion;
        System.out.println("⭐ Suscripción actualizada a: " + tipoSuscripcion);
    }

    public boolean isUsuarioAutenticado() {
        return usuarioAutenticado;
    }

    public String getTipoSuscripcion() {
        return tipoSuscripcion;
    }
}
