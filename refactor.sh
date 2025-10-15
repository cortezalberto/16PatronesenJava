#!/bin/bash

# Crear archivos del patrón Decorator
cat > src/patrones/estructural/decorator/ProductoDecorador.java << 'EOF'
package patrones.estructural.decorator;

import patrones.creacional.factory.Producto;

// Patrón Decorator - Decorador base abstracto para productos
public abstract class ProductoDecorador extends Producto {
    protected Producto productoDecorado;

    public ProductoDecorador(Producto producto) {
        super(producto.getNombre(), producto.getPrecio());
        this.productoDecorado = producto;
    }

    @Override
    public abstract void mostrarInfo();
}
EOF

# Crear decoradores concretos
for file in EnvolturaRegaloDecorador SeguroDecorador GarantiaExtendidaDecorador; do
    case $file in
        EnvolturaRegaloDecorador)
            cat > src/patrones/estructural/decorator/${file}.java << 'EOF'
package patrones.estructural.decorator;

import patrones.creacional.factory.Producto;

// Patrón Decorator - Decorador concreto: Envoltura de Regalo
public class EnvolturaRegaloDecorador extends ProductoDecorador {
    private static final double COSTO_ENVOLTURA = 3.50;

    public EnvolturaRegaloDecorador(Producto producto) {
        super(producto);
    }

    @Override
    public void mostrarInfo() {
        productoDecorado.mostrarInfo();
        System.out.println("  + Envoltura de regalo ($" + COSTO_ENVOLTURA + ")");
    }

    @Override
    public double getPrecio() {
        return productoDecorado.getPrecio() + COSTO_ENVOLTURA;
    }

    @Override
    public String getNombre() {
        return productoDecorado.getNombre() + " [Con envoltura de regalo]";
    }
}
EOF
            ;;
        SeguroDecorador)
            cat > src/patrones/estructural/decorator/${file}.java << 'EOF'
package patrones.estructural.decorator;

import patrones.creacional.factory.Producto;

// Patrón Decorator - Decorador concreto: Seguro
public class SeguroDecorador extends ProductoDecorador {
    private static final double PORCENTAJE_SEGURO = 0.10; // 10% del precio base

    public SeguroDecorador(Producto producto) {
        super(producto);
    }

    @Override
    public void mostrarInfo() {
        productoDecorado.mostrarInfo();
        double costoSeguro = productoDecorado.getPrecio() * PORCENTAJE_SEGURO;
        System.out.println("  + Seguro contra daños ($" + String.format("%.2f", costoSeguro) + ")");
    }

    @Override
    public double getPrecio() {
        return productoDecorado.getPrecio() * (1 + PORCENTAJE_SEGURO);
    }

    @Override
    public String getNombre() {
        return productoDecorado.getNombre() + " [Con seguro]";
    }
}
EOF
            ;;
        GarantiaExtendidaDecorador)
            cat > src/patrones/estructural/decorator/${file}.java << 'EOF'
package patrones.estructural.decorator;

import patrones.creacional.factory.Producto;

// Patrón Decorator - Decorador concreto: Garantía Extendida
public class GarantiaExtendidaDecorador extends ProductoDecorador {
    private int mesesExtra;
    private static final double COSTO_POR_MES = 2.50;

    public GarantiaExtendidaDecorador(Producto producto, int mesesExtra) {
        super(producto);
        this.mesesExtra = mesesExtra;
    }

    @Override
    public void mostrarInfo() {
        productoDecorado.mostrarInfo();
        double costoTotal = mesesExtra * COSTO_POR_MES;
        System.out.println("  + Garantía extendida +" + mesesExtra + " meses ($" + String.format("%.2f", costoTotal) + ")");
    }

    @Override
    public double getPrecio() {
        return productoDecorado.getPrecio() + (mesesExtra * COSTO_POR_MES);
    }

    @Override
    public String getNombre() {
        return productoDecorado.getNombre() + " [Garantía extendida +" + mesesExtra + " meses]";
    }
}
EOF
            ;;
    esac
done

echo "Refactorización del patrón Decorator completada"
