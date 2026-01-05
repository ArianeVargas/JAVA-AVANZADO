package SolicitudRechazadaTest;

import ejercicio3.Solicitud;
import ejercicio3.SolicitudServicio;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class noSePuedeValidarUnaSolicitudRechazada {

    @Test
    void noSePuedeValidarUnaSolicitudRechazada() {
        Solicitud solicitud = new SolicitudServicio("XXX-123", "Ana");

        try {
            solicitud.validar();
        } catch (Exception ignored) {
        }

        assertThrows(
                IllegalStateException.class,
                solicitud::validar
        );
    }
}
