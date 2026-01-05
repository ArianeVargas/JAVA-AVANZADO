package SolicitudCreadaTest;

import ejercicio3.EstadoSSolicitud;
import ejercicio3.Solicitud;
import ejercicio3.SolicitudServicio;
import exceptions.ValidacionSolicitudException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class cuandoSolicitudCreadaEsValida_pasaAValidada {

    @Test
    void cuandoSolicitudCreadaEsValida_pasaAValidada() throws ValidacionSolicitudException {
        Solicitud solicitud = new SolicitudServicio("SOL-123", "Ana");

        solicitud.validar();

        assertEquals(
                EstadoSSolicitud.RECHAZADA,
                solicitud.getEstadoActual()
        );
    }
}
