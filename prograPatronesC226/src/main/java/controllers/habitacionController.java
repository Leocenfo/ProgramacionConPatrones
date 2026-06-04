package controllers;

import models.*;
import java.util.ArrayList;

public class habitacionController {
//    Solo es un paso hacia el DAO (Acceso de Datos en Objetos)
//        Funciones

    private ArrayList<habitacion> habitaciones;
    private int[] contadorPorTipo = new int[3];
    public habitacionController() {
        habitaciones = new ArrayList<>();
    }

    // Registrar habitación
    public void registrarHabitacion(habitacion habitacion) {
        habitaciones.add(habitacion);

        // Actualizar contador
        if (habitacion.getTipoHabitacion().equals("Habitación Estándar")) {
            contadorPorTipo[0]++;
        } else if (habitacion.getTipoHabitacion().equals("Habitación Deluxe")) {
            contadorPorTipo[1]++;
        } else if (habitacion.getTipoHabitacion().equals("Suite Presidencial")) {
            contadorPorTipo[2]++;
        }

        System.out.println("✓ Habitación registrada exitosamente");
    }

    // Mostrar todas las habitaciones
    public void mostrarTodasHabitaciones() {
        if (habitaciones.isEmpty()) {
            System.out.println("No hay habitaciones registradas");
            return;
        }

        System.out.println("\n=== LISTA DE HABITACIONES ===");
        for (habitacion h : habitaciones) {
            h.mostrarInformacion();
        }
    }

    // Buscar habitación por número
    public habitacion buscarHabitacion(int numero) {
        for (habitacion h : habitaciones) {
            if (h.getNumeroHabitacion() == numero) {
                return h;
            }
        }
        return null;
    }

    // Calcular costo de hospedaje
    public double calcularCostoHospedaje(int numeroHabitacion, int noches) {
        habitacion h = buscarHabitacion(numeroHabitacion);
        if (h == null) {
            System.out.println("Habitación no encontrada");
            return -1;
        }

        if (h.getEstado().equalsIgnoreCase("Ocupada")) {
            System.out.println("La habitación está ocupada");
            return -1;
        }

        double costo = h.calcularCostoHospedaje(noches);

        System.out.println("\n=== DETALLE DE COSTO ===");
        System.out.println("Habitación: " + h.getTipoHabitacion());
        System.out.println("Precio Base: ₡" + h.getPrecioBase());
        System.out.println("Noches: " + noches);
        System.out.println("Costo Total: ₡" + costo);

        return costo;
    }

    // Cambiar estado de habitación
    public void cambiarEstadoHabitacion(int numero, String nuevoEstado) {
        habitacion h = buscarHabitacion(numero);
        if (h != null) {
            h.setEstado(nuevoEstado);
            System.out.println("Estado actualizado a: " + nuevoEstado);
        } else {
            System.out.println("Habitación no encontrada");
        }
    }

    // Mostrar estadísticas con el segundo arreglo
    public void mostrarEstadisticas() {
        System.out.println("\n=== ESTADÍSTICAS ===");
        System.out.println("Habitaciones Estándar: " + contadorPorTipo[0]);
        System.out.println("Habitaciones Deluxe: " + contadorPorTipo[1]);
        System.out.println("Suites Presidenciales: " + contadorPorTipo[2]);
        System.out.println("Total de habitaciones: " + habitaciones.size());
    }
}
