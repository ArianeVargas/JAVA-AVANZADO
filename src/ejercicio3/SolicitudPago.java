package ejercicio3;

import exceptions.ValidacionSolicitudException;

public class SolicitudPago extends Solicitud {
    private double monto;

    public SolicitudPago(String codigo, String solicitante, double monto) {
        super(codigo, solicitante);
        this.monto = monto;
    }

    @Override
    public void validarEspecifico() throws ValidacionSolicitudException {
            if (!getCodigo().startsWith("PAG-")) {
                throw new ValidacionSolicitudException("Código inválido: " + getCodigo() + ". Debe iniciar con PAG- ");
            }

            if (monto <= 0) {
                throw new ValidacionSolicitudException("El monto debe ser mayor que cero.");
            }
    }
}
