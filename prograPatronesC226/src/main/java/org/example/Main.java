package org.example;

import controllers.habitacionController;
import models.*;

    public class Main {
        public static void main(String[] args) {
            // Crear controlador
            habitacionController controller = new habitacionController();

            //Registrar habitaciones
            // ABSTRACCIÓN: No se puede crear 'new habitacion()' porque es abstracta
            // HERENCIA: las habitaciones de aqui abajo heredan de habitacion
            System.out.println("REGISTRO DE HABITACIONES");
            habitacion estandar = new habitacionEstandar(101, "Estándar", 25000, "Disponible");
            habitacion deluxe = new habitacionDeluxe(201, "Deluxe", 45000, "Disponible");
            habitacion suite = new habitacionSuite(301, "Suite Presidencial", 80000, "Disponible");

            controller.registrarHabitacion(estandar);
            controller.registrarHabitacion(deluxe);
            controller.registrarHabitacion(suite);

            //Mostrar información
            System.out.println("\nINFORMACIÓN DE HABITACIONES");
            controller.mostrarTodasHabitaciones();

            //Calculo de costo para las 3 noches
            System.out.println("\nCÁLCULO DE COSTOS (3 noches)");

            System.out.println("\nHabitación Estándar");
            System.out.println("Precio Base: ₡25000");
            //profe este seria el polimorfismo abajo estarian los de mas polimorfismos
            System.out.println("Costo Total: ₡" + estandar.calcularCostoHospedaje(3));

            System.out.println("\nHabitación Deluxe");
            System.out.println("Precio Base: ₡45000");
            System.out.println("Costo Total: ₡" + deluxe.calcularCostoHospedaje(3));

            System.out.println("\nSuite Presidencial");
            System.out.println("Precio Base: ₡80000");
            System.out.println("Costo Total: ₡" + suite.calcularCostoHospedaje(3));

            // Mostrar estadísticas
            System.out.println("\n=== ESTADÍSTICAS ===");
            controller.mostrarEstadisticas();
        }
    }

    // comentarios del profe

    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
// to see how IntelliJ IDEA suggests fixing it

//Abstracion, Encapsulamiento, Herencia, Poliformismo
//Planteamiento del Problema
//
//Una cadena hotelera necesita desarrollar un sistema que permita administrar diferentes tipos de habitaciones.
//
//Todas las habitaciones comparten la siguiente información:
//
//Número de habitación.
//Tipo de habitación.
//Precio por noche.
//Estado (Disponible u Ocupada).
//
//        Sin embargo, cada tipo de habitación debe calcular su costo de hospedaje de forma diferente.
//
//El sistema debe manejar las siguientes categorías:
//Habitación Estándar
//
//Cobra únicamente el precio base por noche.
//
//Habitación Deluxe
//
//Cobra el precio base más un recargo del 15%.
//
//Suite Presidencial
//
//Cobra el precio base más un recargo del 30%.
