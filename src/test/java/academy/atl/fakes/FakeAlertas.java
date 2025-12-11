package academy.atl.fakes;

import academy.atl.dominio.ServicioAlertas;

import java.util.ArrayList;
import java.util.List;

public class FakeAlertas implements ServicioAlertas {

    private final List<String> registros = new ArrayList<>();

    @Override
    public void enviar(String mensaje) {
        registros.add(mensaje);
    }

    public List<String> getRegistros() {
        return registros;
    }
}