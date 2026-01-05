package ejercicio3.contrato;

import ejercicio3.EstadoSSolicitud;
import ejercicio3.Solicitud;
import exceptions.ValidacionSolicitudException;

public interface EstadoSolicitud {
    void validar(Solicitud solicitud) throws ValidacionSolicitudException;
    EstadoSSolicitud tipo();
}