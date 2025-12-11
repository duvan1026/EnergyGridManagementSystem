package academy.atl.controlador;

import academy.atl.dominio.Bateria;
import academy.atl.dominio.SensorConsumo;
import academy.atl.dominio.SensorProduccion;
import academy.atl.dominio.ServicioAlertas;

public class ControladorEnergia {

    public enum Estado {
        EXCESO_ALMACENADO,
        DEFICIT,
        SIN_CAMBIOS
    }

    // --- Variables ---
    private final SensorProduccion produccion;
    private final SensorConsumo consumo;
    private final Bateria bateria;
    private final ServicioAlertas alertas;

    // --- Constructor ---
    public ControladorEnergia(SensorProduccion p, SensorConsumo c, Bateria b, ServicioAlertas a) {
        this.produccion = p;
        this.consumo = c;
        this.bateria = b;
        this.alertas = a;
    }

    // --- Lógica principal ---
    public Estado procesarCiclo() {

        double prod = produccion.obtenerProduccion();
        double cons = consumo.obtenerConsumo();
        double neto = prod - cons;

        if (neto > 0) { // hay exceso → almacenar
            bateria.almacenar(neto);
            return Estado.EXCESO_ALMACENADO;
        }

        if (neto < 0 && bateria.getNivel() <= 0) {
            alertas.enviar("Déficit crítico de energía");
            return Estado.DEFICIT;
        }

        return Estado.SIN_CAMBIOS;
    }
}
