package models;

public class habitacionDeluxe extends habitacion {
    public habitacionDeluxe(int numeroHabitacion, String nombreHabitacion, double precioBase, String estado) {
        super(numeroHabitacion, nombreHabitacion, precioBase, estado, "Habitación Deluxe");
    }

    @Override
    public double calcularCostoHospedaje(int noches) {
        // Cobra el precio base más un recargo del 15%
        double recargo = getPrecioBase() * 0.15;
        double precioConRecargo = getPrecioBase() + recargo;
        return precioConRecargo * noches;
    }
}
