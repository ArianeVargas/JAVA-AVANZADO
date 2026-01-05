package ejercicio3;

import ejercicio3.contrato.EstadoSolicitud;

public class EstadoValidada implements EstadoSolicitud {

    @Override
    public void validar(Solicitud solicitud) {
        throw new IllegalStateException(
                "No se puede validar una solicitud ya validada"
        );
    }

    @Override
    public EstadoSSolicitud tipo() {
        return EstadoSSolicitud.VALIDADA;
    }
}
