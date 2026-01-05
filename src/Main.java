import ejercicio2.Tarjeta;
import ejercicio3.SolicitudPago;
import ejercicio3.SolicitudServicio;
import exceptions.ValidacionSolicitudException;

import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        /*Set<ExpedienteDigital> expedientes = new HashSet<>();

        expedientes.add(new ExpedienteDigital("EXP-2025"));
        expedientes.add(new ExpedienteDigital("EXP-2025"));
        expedientes.add(new ExpedienteDigital("EXP-2026"));
        expedientes.add(new ExpedienteDigital("DFF-2024"));

        for (ExpedienteDigital e: expedientes) {
            try {
                e.validar();
            } catch (exceptions.ValidacionExpedienteException ex) {
                System.out.println("Error de validación: " + ex.getMessage());
            } finally {
                System.out.println("Procesado expediente con ID: " + e.getIdExpediente());
            }
        }*/

       /* Tarjeta tarjeta =  new Tarjeta(1000, 0.05);
        tarjeta.procesarPago();*/

        Set<SolicitudServicio> solicitudServicios = new HashSet<>();

        solicitudServicios.add(new SolicitudServicio("SOL-1001", "Juan Perez"));
        solicitudServicios.add(new SolicitudServicio("SOL-1001", "Maria Lopez"));
        solicitudServicios.add(new SolicitudServicio("SOL-1002", "Ana"));
        solicitudServicios.add(new SolicitudServicio("XXX-9999", "Andres"));

        for (SolicitudServicio s : solicitudServicios) {
            try {
                s.validar();
                System.out.println("Solicitud " + s.getCodigo() + " VALIDADA");
            } catch (ValidacionSolicitudException ex) {
                System.out.println("Error validando solicitud " + s.getCodigo() + ": " + ex.getMessage());
            } catch (IllegalStateException ex) {
                System.out.println("Estado inválido para " + s.getCodigo() + ": " + ex.getMessage());
            } finally {
                System.out.println(
                        "Estado final de " + s.getCodigo() + ": " + s.getEstadoActual()
                );
            }
        }

        System.out.println();
        System.out.println("--- Procesando Solicitudes de Pago ---");
        System.out.println();

        Set<SolicitudPago> solicitudPagos = new HashSet<>();
        solicitudPagos.add(new SolicitudPago("PAG-2001", "Carlos Gomez", 150.0));
        solicitudPagos.add(new SolicitudPago("PAG-2001", "Luisa Martinez", 200.0));
        solicitudPagos.add(new SolicitudPago("PAG-2002", "Miguel", -50.0));
        solicitudPagos.add(new SolicitudPago("XXX-3000", "Sofia", 100.0));

        for (SolicitudPago p: solicitudPagos) {
            try {
                p.validar();
            } catch (exceptions.ValidacionSolicitudException ex) {
                System.out.println("Error validando solicitud " + p.getCodigo() + ": " + ex.getMessage());
            } finally {
                System.out.println("Finalizado procesamiento de solicitud " + p.getCodigo());
            }
        }
    }
}