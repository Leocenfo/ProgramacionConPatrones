package view;
//Solo llama el controlador o controllers
// aqui llamo los controladores profe
import controllers.habitacionController;
import models.*;
import java.util.Scanner;

public class habitacionView {
    private habitacionController controller;
    private Scanner scanner;

    // Constructor
    public habitacionView() {
        controller = new habitacionController();
        scanner = new Scanner(System.in);
    }

    public void mostrarMenu() {
        int opcion;
        do {
            System.out.println("\n=== SISTEMA HOTELERO ===");
            System.out.println("1. Registrar habitación");
            System.out.println("2. Mostrar todas las habitaciones");
            System.out.println("3. Calcular costo de hospedaje");
            System.out.println("4. Cambiar estado de habitación");
            System.out.println("5. Mostrar estadísticas");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer

            switch(opcion) {
                case 1:
                    registrarHabitacion();
                    break;
                case 2:
                    controller.mostrarTodasHabitaciones();
                    break;
                case 3:
                    calcularCosto();
                    break;
                case 4:
                    cambiarEstado();
                    break;
                case 5:
                    controller.mostrarEstadisticas();
                    break;
                case 6:
                    System.out.println("¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción inválida");
            }
        } while(opcion != 6);
    }

    private void registrarHabitacion() {
        System.out.println("\n=== REGISTRAR HABITACIÓN ===");
        System.out.println("1. Habitación Estándar");
        System.out.println("2. Habitación Deluxe");
        System.out.println("3. Suite Presidencial");
        System.out.print("Seleccione tipo: ");
        int tipo = scanner.nextInt();

        System.out.print("Número de habitación: ");
        int numero = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Nombre de habitación: ");
        String nombre = scanner.nextLine();

        System.out.print("Precio base: ₡");
        double precio = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Estado (Disponible/Ocupada): ");
        String estado = scanner.nextLine();

        habitacion nuevaHabitacion = null;

        switch(tipo) {
            case 1:
                nuevaHabitacion = new habitacionEstandar(numero, nombre, precio, estado);
                break;
            case 2:
                nuevaHabitacion = new habitacionDeluxe(numero, nombre, precio, estado);
                break;
            case 3:
                nuevaHabitacion = new habitacionSuite(numero, nombre, precio, estado);
                break;
            default:
                System.out.println("Tipo inválido");
                return;
        }

        controller.registrarHabitacion(nuevaHabitacion);
    }

    private void calcularCosto() {
        System.out.println("\n=== CALCULAR COSTO DE HOSPEDAJE ===");
        System.out.print("Número de habitación: ");
        int numero = scanner.nextInt();

        System.out.print("Número de noches: ");
        int noches = scanner.nextInt();

        double costo = controller.calcularCostoHospedaje(numero, noches);
        if (costo != -1) {
            System.out.println("\nCosto total a pagar: ₡" + costo);
        }
    }

    private void cambiarEstado() {
        System.out.println("\n=== CAMBIAR ESTADO DE HABITACIÓN ===");
        System.out.print("Número de habitación: ");
        int numero = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Nuevo estado (Disponible/Ocupada): ");
        String estado = scanner.nextLine();

        controller.cambiarEstadoHabitacion(numero, estado);
    }
}