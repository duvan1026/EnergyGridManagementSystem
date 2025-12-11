package academy.atl.Pruebas;

import academy.atl.controlador.ControladorEnergia;
import academy.atl.fakes.FakeAlertas;
import academy.atl.fakes.FakeBattery;
import academy.atl.stubs.StubConsumo;
import academy.atl.stubs.StubProduccion;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ControladorEnergiaTest {

    @Test
    void almacenarExcedenteCuandoProduccionMayorConsumo() {

        // FAKES y STUBS
        FakeBattery bateria = new FakeBattery(5, 10);   // nivel inicial 5, max 10
        StubProduccion produccionStub = new StubProduccion(8); // producción 8
        StubConsumo consumoStub = new StubConsumo(3);          // consumo 3
        FakeAlertas alertas = new FakeAlertas();

        // Controlador
        ControladorEnergia controlador =
                new ControladorEnergia(produccionStub, consumoStub, bateria, alertas);

        // Ejecutar
        ControladorEnergia.Estado estado = controlador.procesarCiclo();

        // Verificaciones
        assertEquals(ControladorEnergia.Estado.EXCESO_ALMACENADO, estado);
        assertEquals(10, bateria.getNivel());  // 5 + 5 = 10 (capacidad máxima)
        assertTrue(alertas.getRegistros().isEmpty()); // No envía alertas
    }
}
