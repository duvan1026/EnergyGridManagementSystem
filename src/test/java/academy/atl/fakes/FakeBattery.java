package academy.atl.fakes;

import academy.atl.dominio.Bateria;

public class FakeBattery implements Bateria {

    private double nivel;
    private final double capacidadMax;

    public FakeBattery(double nivelInicial, double capacidadMax) {
        this.nivel = nivelInicial;
        this.capacidadMax = capacidadMax;
    }

    @Override
    public double getNivel() {
        return nivel;
    }

    @Override
    public double getCapacidadMax() {
        return capacidadMax;
    }

    @Override
    public void almacenar(double kwh) {
        nivel = Math.min(capacidadMax, nivel + kwh);
    }
}