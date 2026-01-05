package ejercicio3;

import ejercicio3.contrato.EstadoSolicitud;

public class EstadoRechazada implements EstadoSolicitud {

    @Override
    public void validar(Solicitud solicitud) {
        throw new IllegalStateException(
                "No se puede validar una solicitud rechazada"
        );
    }

    @Override
    public EstadoSSolicitud tipo() {
        return EstadoSSolicitud.RECHAZADA;
    }
}
