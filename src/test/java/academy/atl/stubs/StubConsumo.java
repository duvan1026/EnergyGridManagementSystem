package academy.atl.stubs;

import academy.atl.dominio.SensorConsumo;

public class StubConsumo implements SensorConsumo {
    private final double valor;

    public StubConsumo(double valor) {
        this.valor = valor;
    }

    @Override
    public double obtenerConsumo() {
        return valor;
    }
}
