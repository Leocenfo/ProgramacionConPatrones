package models;

public class habitacionSuite extends habitacion{
    public habitacionSuite(int numeroHabitacion, String nombreHabitacion, double precioBase, String estado) {
        super(numeroHabitacion, nombreHabitacion, precioBase, estado, "Suite Presidencial");
    }

    @Override
    public double calcularCostoHospedaje(int noches) {
        // Cobra el precio base más un recargo del 30%
        double recargo = getPrecioBase() * 0.30;
        double precioConRecargo = getPrecioBase() + recargo;
        return precioConRecargo * noches;
    }
}
