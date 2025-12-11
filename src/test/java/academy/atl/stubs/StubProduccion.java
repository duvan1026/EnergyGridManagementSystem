package academy.atl.stubs;

import academy.atl.dominio.SensorProduccion;

public class StubProduccion implements SensorProduccion {
    private final double valor;

    public StubProduccion(double valor) {
        this.valor = valor;
    }

    @Override
    public double obtenerProduccion() {
        return valor;
    }
}
