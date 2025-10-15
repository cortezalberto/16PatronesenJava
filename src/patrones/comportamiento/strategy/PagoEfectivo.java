package patrones.comportamiento.strategy;

/**
 * Patrón Strategy - Estrategia concreta: Pago en Efectivo
 */
public class PagoEfectivo implements EstrategiaPago {

    @Override
    public void pagar(double monto) {
        System.out.println("Pagando $" + monto + " en efectivo. Se aplicó 5% descuento.");
        System.out.printf("Total a pagar: $%.2f\n", monto * 0.95);
    }
}
