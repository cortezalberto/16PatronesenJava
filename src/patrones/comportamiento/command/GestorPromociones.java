package patrones.comportamiento.command;

import java.util.ArrayList;
import java.util.List;

/**
 * Invoker - Gestor que ejecuta y mantiene historial de comandos
 * Permite deshacer operaciones
 */
public class GestorPromociones {
    private List<Command> historial;
    private int posicionActual;

    public GestorPromociones() {
        this.historial = new ArrayList<>();
        this.posicionActual = -1;
    }

    /**
     * Ejecuta un comando y lo agrega al historial
     */
    public void ejecutarComando(Command comando) {
        // Eliminar comandos que están después de la posición actual
        // (si se deshizo algo y luego se ejecuta un nuevo comando)
        while (historial.size() > posicionActual + 1) {
            historial.remove(historial.size() - 1);
        }

        comando.ejecutar();
        historial.add(comando);
        posicionActual++;

        System.out.println("→ Ejecutado: " + comando.getDescripcion());
    }

    /**
     * Deshace el último comando ejecutado
     */
    public void deshacer() {
        if (posicionActual < 0) {
            System.out.println("⚠ No hay comandos para deshacer");
            return;
        }

        Command comando = historial.get(posicionActual);
        comando.deshacer();
        posicionActual--;
    }

    /**
     * Rehace el comando que fue deshecho
     */
    public void rehacer() {
        if (posicionActual >= historial.size() - 1) {
            System.out.println("⚠ No hay comandos para rehacer");
            return;
        }

        posicionActual++;
        Command comando = historial.get(posicionActual);
        comando.ejecutar();
        System.out.println("↻ Rehecho: " + comando.getDescripcion());
    }

    /**
     * Muestra el historial de comandos ejecutados
     */
    public void mostrarHistorial() {
        System.out.println("\n--- HISTORIAL DE PROMOCIONES ---");
        if (historial.isEmpty()) {
            System.out.println("(vacío)");
        } else {
            for (int i = 0; i < historial.size(); i++) {
                String marcador = (i == posicionActual) ? "→" : " ";
                String estado = (i <= posicionActual) ? "✓" : "✗";
                System.out.println(marcador + " [" + estado + "] " + (i + 1) + ". " +
                    historial.get(i).getDescripcion());
            }
        }
        System.out.println("--------------------------------\n");
    }

    /**
     * Limpia el historial
     */
    public void limpiarHistorial() {
        historial.clear();
        posicionActual = -1;
        System.out.println("✓ Historial limpiado");
    }

    public boolean hayComandosParaDeshacer() {
        return posicionActual >= 0;
    }

    public boolean hayComandosParaRehacer() {
        return posicionActual < historial.size() - 1;
    }

    public int getTamanioHistorial() {
        return historial.size();
    }
}
