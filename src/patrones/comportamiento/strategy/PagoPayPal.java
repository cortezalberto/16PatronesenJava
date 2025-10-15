package patrones.comportamiento.strategy;

/**
 * Patrón Strategy - Estrategia concreta: Pago con PayPal
 */
public class PagoPayPal implements EstrategiaPago {
    private String email;

    public PagoPayPal(String email) {
        this.email = email;
    }

    @Override
    public void pagar(double monto) {
        System.out.println("Pagando $" + monto + " con PayPal desde la cuenta: " + email);
    }
}
