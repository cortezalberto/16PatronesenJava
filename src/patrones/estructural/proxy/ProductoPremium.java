package patrones.estructural.proxy;

/**
 * Subject - Interfaz común para RealSubject y Proxy
 */
public interface ProductoPremium {
    void mostrarDetalles();
    double getPrecio();
    String getNombre();
    void descargarContenidoDigital();
}
