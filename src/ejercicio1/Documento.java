package ejercicio1;

import exceptions.ValidacionExpedienteException;

public abstract class Documento {
    protected String nombre;

    public Documento(String nombre) {
        this.nombre = nombre;
    }

    protected abstract void validar() throws ValidacionExpedienteException;
}
