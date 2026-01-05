package ejercicio3;

import exceptions.ValidacionSolicitudException;

public class SolicitudServicio extends Solicitud {

    public SolicitudServicio(String codigo, String solicitante) {
        super(codigo, solicitante);
    }

    @Override
    public void validarEspecifico() throws ValidacionSolicitudException {
            if (!getCodigo().startsWith("SOL-")) {
                throw new ValidacionSolicitudException("Código inválido: " + getCodigo() + ". Debe iniciar con SOL-");
            }
    }
}
