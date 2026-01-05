package ejercicio3;

import ejercicio3.contrato.EstadoSolicitud;
import exceptions.ValidacionSolicitudException;

public class EstadoCreada implements EstadoSolicitud {

    @Override
    public void validar(Solicitud solicitud) throws ValidacionSolicitudException {
        try {
            solicitud.validarDatosBasicos();
            solicitud.validarEspecifico();
            solicitud.cambiarEstado(EstadoSSolicitud.VALIDADA);
            System.out.println("Solicitud validada correctamente.");
        } catch (ValidacionSolicitudException e) {
            solicitud.cambiarEstado(EstadoSSolicitud.RECHAZADA);
            throw e;
        }
    }

    @Override
    public EstadoSSolicitud tipo() {
        return EstadoSSolicitud.CREADA;
    }

}
