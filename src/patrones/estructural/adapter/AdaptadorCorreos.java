package patrones.estructural.adapter;

/**
 * Adaptador para Correos
 * Adapta la API de Correos (gramos) a la interfaz ServicioEnvio
 */
public class AdaptadorCorreos implements ServicioEnvio {
    private SistemaCorreos sistemaCorreos;
    private static final double KG_TO_GRAMS = 1000.0; // 1 kg = 1000 gramos

    public AdaptadorCorreos(SistemaCorreos sistemaCorreos) {
        this.sistemaCorreos = sistemaCorreos;
    }

    @Override
    public void enviarPaquete(String direccion, double peso) {
        // Convertir kg a gramos
        double pesoGramos = peso * KG_TO_GRAMS;
        sistemaCorreos.enviar(direccion, pesoGramos);
    }

    @Override
    public double calcularCosto(String direccion, double peso) {
        // Convertir kg a gramos
        double pesoGramos = peso * KG_TO_GRAMS;
        return sistemaCorreos.precio(pesoGramos);
    }

    @Override
    public String obtenerEstado() {
        return sistemaCorreos.estado();
    }
}
