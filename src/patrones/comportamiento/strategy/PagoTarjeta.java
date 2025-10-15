package patrones.comportamiento.strategy;

/**
 * Patrón Strategy - Estrategia concreta: Pago con Tarjeta
 */
public class PagoTarjeta implements EstrategiaPago {
    private String numeroTarjeta;

    public PagoTarjeta(String numeroTarjeta) {
        this.numeroTarjeta = numeroTarjeta;
    }

    @Override
    public void pagar(double monto) {
        String ultimosDigitos = numeroTarjeta.substring(numeroTarjeta.length() - 4);
        System.out.println("Pagando $" + monto + " con tarjeta terminada en " + ultimosDigitos);
    }
}
