package patrones.creacional.prototype;

import java.util.HashMap;
import java.util.Map;

/**
 * Registro centralizado de prototipos
 * Permite almacenar y recuperar prototipos predefinidos
 */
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

        // Prototipo de Smartphone
        ProductoPrototype phoneBase = new ProductoPrototype("Smartphone Base", 499.99, "Electrónicos");
        phoneBase.agregarEspecificacion("Pantalla", "6.1 pulgadas");
        phoneBase.agregarEspecificacion("Cámara", "12MP");
        phoneBase.agregarEspecificacion("Batería", "3000mAh");
        prototipos.put("smartphone", phoneBase);

        // Prototipo de Libro
        ProductoPrototype libroBase = new ProductoPrototype("Libro Base", 19.99, "Libros");
        libroBase.agregarEspecificacion("Páginas", "300");
        libroBase.agregarEspecificacion("Editorial", "Editorial Genérica");
        libroBase.agregarEspecificacion("Idioma", "Español");
        prototipos.put("libro", libroBase);
    }

    public ProductoPrototype obtenerPrototipo(String tipo) {
        ProductoPrototype prototipo = prototipos.get(tipo);
        if (prototipo != null) {
            return prototipo.clonar();
        }
        throw new IllegalArgumentException("Prototipo no encontrado: " + tipo);
    }

    public void registrarPrototipo(String clave, ProductoPrototype prototipo) {
        prototipos.put(clave, prototipo);
    }
}
