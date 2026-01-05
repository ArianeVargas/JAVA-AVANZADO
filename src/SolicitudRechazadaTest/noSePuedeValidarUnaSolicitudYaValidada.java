package SolicitudRechazadaTest;

import ejercicio3.Solicitud;
import ejercicio3.SolicitudServicio;
import exceptions.ValidacionSolicitudException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class noSePuedeValidarUnaSolicitudYaValidada {

    @Test
    void noSePuedeValidarUnaSolicitudYaValidada() throws ValidacionSolicitudException {
        Solicitud solicitud = new SolicitudServicio("SOL-123", "Ana");
        solicitud.validar();

        assertThrows(
                IllegalStateException.class,
                solicitud::validar
        );
    }

}
