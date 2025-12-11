package academy.atl.dominio;

public interface Bateria {
    double getNivel();
    double getCapacidadMax();
    void almacenar(double kwh);
}
