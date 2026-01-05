package ejercicio2;

public class Tarjeta extends MetodoPago {
    private double porcentaje; // Ej: 0.02

    // Así se "pide": agregándolo como parámetro
    public Tarjeta(double monto, double porcentaje) {
        super(monto);
        this.porcentaje = porcentaje;
    }

    @Override
    public void procesarPago() {
        double total = monto + (monto * porcentaje);
        System.out.println("Pago con tarjeta. Total: " + total);
    }
}
