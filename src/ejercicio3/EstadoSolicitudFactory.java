package ejercicio3;

import ejercicio3.contrato.EstadoSolicitud;

public final class EstadoSolicitudFactory {

    private static final EstadoSolicitud CREADA = new EstadoCreada();
    private static final EstadoSolicitud VALIDADA = new EstadoValidada();
    private static final EstadoSolicitud RECHAZADA = new EstadoRechazada();

    private EstadoSolicitudFactory() {
        // evitar instanciación
    }

    public static EstadoSolicitud obtenerEstado(EstadoSSolicitud tipo) {
        return switch (tipo) {
            case CREADA -> CREADA;
            case VALIDADA -> VALIDADA;
            case RECHAZADA -> RECHAZADA;
        };
    }
}
