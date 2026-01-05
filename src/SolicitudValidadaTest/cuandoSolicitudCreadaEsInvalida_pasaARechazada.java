package SolicitudValidadaTest;

import ejercicio3.EstadoSSolicitud;
import ejercicio3.Solicitud;
import ejercicio3.SolicitudServicio;
import exceptions.ValidacionSolicitudException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class cuandoSolicitudCreadaEsInvalida_pasaARechazada {

    @Test
    void cuandoSolicitudCreadaEsInvalida_pasaARechazada() {
        Solicitud solicitud = new SolicitudServicio("XXX-123", "Ana");

        assertThrows(
                ValidacionSolicitudException.class,
                solicitud::validar
        );

        assertEquals(
                EstadoSSolicitud.RECHAZADA,
                solicitud.getEstadoActual()
        );
    }
}
