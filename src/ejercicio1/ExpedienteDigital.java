package ejercicio1;

import exceptions.ValidacionExpedienteException;

import java.util.Objects;
public class ExpedienteDigital extends Documento {
    private String idExpediente;

    public ExpedienteDigital(String s) {
        super("Expediente Digital");
        this.idExpediente = s;
    }

    public String getIdExpediente() {
        return idExpediente;
    }

    public void setIdExpediente(String idExpediente) {
        this.idExpediente = idExpediente;
    }

    @Override
    public void validar() throws ValidacionExpedienteException {
        if (!idExpediente.startsWith("EXP-")) {
            throw new ValidacionExpedienteException("El id del expediente " + idExpediente + " no inicia con EXP-");
        }
        System.out.println("Expediente " + idExpediente + " validado con éxito.");
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true; // ¿Son el mismo?
        if (obj == null || getClass() != obj.getClass()) return false; // ¿Es nulo o de otra clase?
        ExpedienteDigital other = (ExpedienteDigital) obj; // Convertimos
        // Aquí falta la comparación final...
        return Objects.equals(this.idExpediente, other.idExpediente);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idExpediente);
    }
}
