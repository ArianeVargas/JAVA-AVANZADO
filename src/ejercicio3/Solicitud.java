package ejercicio3;

import ejercicio3.contrato.EstadoSolicitud;
import exceptions.ValidacionSolicitudException;

import java.util.Objects;

public abstract class Solicitud {

    private final String codigo;
    private final String solicitante;
    private EstadoSolicitud estado;

    protected Solicitud(String codigo, String solicitante) {
        this.codigo = codigo;
        this.solicitante = solicitante;
        this.estado = EstadoSolicitudFactory.obtenerEstado(EstadoSSolicitud.CREADA);
    }

    public void validar() throws ValidacionSolicitudException {
        estado.validar(this);
    }

    protected void cambiarEstado(EstadoSSolicitud nuevoEstado) {
        this.estado = EstadoSolicitudFactory.obtenerEstado(nuevoEstado);
    }

    protected void validarDatosBasicos() throws ValidacionSolicitudException {
        if (codigo == null || codigo.isEmpty()) {
            throw new ValidacionSolicitudException("Código requerido");
        }
        if (solicitante == null || solicitante.length() < 3) {
            throw new ValidacionSolicitudException("Solicitante inválido");
        }
    }

    protected abstract void validarEspecifico() throws ValidacionSolicitudException;

    public String getCodigo() {
        return codigo;
    }

    public String getSolicitante() {
        return solicitante;
    }

    public EstadoSSolicitud getEstadoActual() {
        return estado.tipo();
    }

    @Override
    public boolean equals(Object o) {
        if  (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Solicitud solicitud = (Solicitud) o;
        return Objects.equals(codigo, solicitud.codigo);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(codigo);
    }
}
