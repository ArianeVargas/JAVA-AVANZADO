package ejercicio2;

abstract class MetodoPago {
    protected double monto;
    // 1. Necesitamos un constructor que reciba el monto
    MetodoPago(double monto) {
        this.monto = monto;
    }

    // 2. Un método abstracto que cada uno implemente a su modo
    abstract void procesarPago();
}
