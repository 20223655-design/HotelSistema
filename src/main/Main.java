package main;

import Entidades.*; 
import Personal.Recepcionista; 
import Personal.AdministradorGerencial; 
import Personal.AdministradorSistema; 
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Scanner;
import java.util.Random;


public class Main {
    
    // --- UTILITIES ---
    @SuppressWarnings("deprecation")
    public static Date crearFecha(int anio, int mes, int dia) {
        return new Date(anio - 1900, mes - 1, dia); 
    }

    public static Habitacion buscarHabitacion(List<Habitacion> inventario, int numero) {
        for (Habitacion h : inventario) {
            if (h.getNumero() == numero) {
                return h;
            }
        }
        return null;
    }

    // --- LOGICA PRINCIPAL ---
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Habitacion> inventario = new ArrayList<>();
        
        // Inicializacion de habitaciones
        inventario.add(new Habitacion(101, "Doble", 120.00, 2));
        inventario.add(new Habitacion(205, "Suite", 250.00, 4));
        inventario.add(new Habitacion(303, "Simple", 85.00, 1));
        
        Date fechaContratacion = crearFecha(2023, 1, 15);
        
        // Inicializacion de empleados
        Recepcionista rcp = new Recepcionista(
                "Ana", "Gomez", "R001", 2000.0, "Manana", "987654321", fechaContratacion, "ana@hotel.com", 
                Arrays.asList("Espanol", "Ingles"), 3
        );
        AdministradorGerencial admG = new AdministradorGerencial(
                "Carlos", "Rios", "G001", 5000.0, "Tarde", "999888777", fechaContratacion, "carlos@hotel.com", 
                "Senior"
        );
        AdministradorSistema admS = new AdministradorSistema(
                "Sys", "Admin", "A001", 3500.0, "Noche", "999999999", fechaContratacion, "sys@hotel.com", 
                "sys_user", "secure_pass"
        );

        // ===== LOGIN DEL SISTEMA =====
        boolean accesoConcedido = false;
        do {
            System.out.println("=== LOGIN DEL SISTEMA ===");
            System.out.print("Usuario: ");
            String usuario = scanner.nextLine();
            System.out.print("Contraseña: ");
            String clave = scanner.nextLine();

            if (admS.login(usuario, clave)) {
                accesoConcedido = true;
                System.out.println("Bienvenido al Sistema Hotelero!");
            } else {
                System.err.println("Usuario o contraseña incorrectos. Intente de nuevo.\n");
            }
        } while (!accesoConcedido);

        // ===== MENU PRINCIPAL =====
        int opcion;
        do {
            System.out.println("\n==================================================");
            System.out.println(" SISTEMA HOTELERO - MENU PRINCIPAL ");
            System.out.println("==================================================");
            System.out.println("1. Check-In (Recepcionista)");
            System.out.println("2. Check-Out y Facturacion (Recepcionista)");
            System.out.println("3. Registrar Servicio Adicional (Huesped)");
            System.out.println("4. Gestion Gerencial (Precio / Mantenimiento)");
            System.out.println("5. Reporte de Ocupacion (Admin. Sistema)");
            System.out.println("6. Mostrar Estado de Habitaciones");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");
            
            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine(); 
            } else {
                opcion = -1; 
                scanner.nextLine();
            }

            try {
                switch (opcion) {
                    case 1: realizarCheckIn(scanner, inventario, rcp); break;
                    case 2: realizarCheckOut(scanner, inventario, rcp); break;
                    case 3: registrarServicio(scanner, inventario); break;
                    case 4: menuGerencial(scanner, inventario, admG); break;
                    case 5: generarReporte(inventario, admS); break;
                    case 6: mostrarEstadoHabitaciones(inventario); break;
                    case 0: System.out.println("Adios, cerrando el sistema."); break;
                    default: System.out.println("Opcion no valida. Intente de nuevo.");
                }
            } catch (Exception e) {
                System.err.println("ERROR: Ocurrio un error en la entrada de datos. Asegurese de usar el formato correcto.");
                if (scanner.hasNextLine()) scanner.nextLine();
            }
        } while (opcion != 0);
        
        scanner.close();
    }

    // ====================================================================
    // --- IMPLEMENTACION DE CASOS DE USO ---
    // ====================================================================

    public static void realizarCheckIn(Scanner scanner, List<Habitacion> inventario, Recepcionista rcp) {
        System.out.println("\n--- REGISTRO DE CHECK-IN ---");
        List<Habitacion> disponibles = rcp.buscarHabitacionDisponible(inventario);
        if (disponibles.isEmpty()) {
            System.err.println("ERROR: No hay habitaciones disponibles.");
            return;
        }
        System.out.print("Habitaciones disponibles: ");
        disponibles.forEach(h -> System.out.print(h.getNumero() + " "));
        System.out.print("\nIngrese el NUMERO de Habitacion a ocupar: ");
        int numHab = scanner.nextInt();
        scanner.nextLine(); 
        Habitacion hab = buscarHabitacion(inventario, numHab);
        if (hab == null || !hab.getEstado().equals("Disponible")) {
            System.err.println("ERROR: Habitacion no encontrada o no disponible.");
            return;
        }

        System.out.print("Nombre del Huesped: ");
        String nombre = scanner.nextLine();
        System.out.print("DNI del Huesped: ");
        String dni = scanner.nextLine();
        Huesped huesped = new Huesped(nombre, "N/A", dni, "N/A", "N/A");
        
        System.out.println("Fecha de LLEGADA (Anio Mes Dia):");
        Date llegada = crearFecha(scanner.nextInt(), scanner.nextInt(), scanner.nextInt());
        System.out.println("Fecha de SALIDA (Anio Mes Dia):");
        Date salida = crearFecha(scanner.nextInt(), scanner.nextInt(), scanner.nextInt());
        scanner.nextLine();

        Reservacion reserva = new Reservacion(new Random().nextInt(1000) + 100, llegada, salida, 1, hab, huesped);
        rcp.realizarCheckIn(hab, huesped);
        System.out.println("Reserva #" + reserva.getReservaId() + " creada y Check-In completado.");
    }

    public static void realizarCheckOut(Scanner scanner, List<Habitacion> inventario, Recepcionista rcp) {
        System.out.println("\n--- REGISTRO DE CHECK-OUT Y FACTURACION ---");
        System.out.print("Ingrese el NUMERO de Habitacion para Check-Out: ");
        int numHab = scanner.nextInt();
        scanner.nextLine();
        Habitacion hab = buscarHabitacion(inventario, numHab);
        if (hab == null || !hab.getEstado().equals("Ocupado")) {
            System.err.println("ERROR: Habitacion no encontrada o no esta ocupada.");
            return;
        }
        
        // Fechas simuladas
        Date llegada = crearFecha(2025, 11, 28); 
        Date salida = crearFecha(2025, 11, 30); 
        Reservacion reservaSimulada = new Reservacion(1, llegada, salida, 1, hab, hab.getHuespedActual());
        rcp.realizarCheckOut(hab, reservaSimulada);
    }

    public static void registrarServicio(Scanner scanner, List<Habitacion> inventario) {
        System.out.println("\n--- REGISTRO DE SERVICIO ADICIONAL ---");
        System.out.print("Ingrese el NUMERO de Habitacion Ocupada: ");
        int numHab = scanner.nextInt();
        scanner.nextLine();
        Habitacion hab = buscarHabitacion(inventario, numHab);
        if (hab == null || !hab.getEstado().equals("Ocupado")) {
            System.err.println("ERROR: Habitacion no encontrada o no esta ocupada.");
            return;
        }
        Huesped huesped = hab.getHuespedActual();
        if (huesped != null) {
            huesped.solicitarServicio(hab);
        }
    }

    public static void menuGerencial(Scanner scanner, List<Habitacion> inventario, AdministradorGerencial admG) {
        System.out.println("\n--- MENU GERENCIAL ---");
        System.out.println("1. Cambiar Precio por Noche");
        System.out.println("2. Programar Mantenimiento");
        System.out.println("3. Auditar Estado");
        System.out.print("Seleccione una opcion: ");
        int op = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Ingrese el NUMERO de Habitacion a gestionar: ");
        int numHab = scanner.nextInt();
        scanner.nextLine();
        Habitacion hab = buscarHabitacion(inventario, numHab);
        if (hab == null) {
            System.err.println("ERROR: Habitacion no encontrada.");
            return;
        }

        switch (op) {
            case 1:
                System.out.print("Nuevo Precio por Noche (en Soles): ");
                double nuevoPrecio = scanner.nextDouble();
                scanner.nextLine();
                admG.gestionarPrecioHabitacion(hab, nuevoPrecio); 
                break;
            case 2:
                admG.programarMantenimiento(hab); 
                break;
            case 3:
                System.out.println(admG.auditarEstado(hab));
                break;
            default:
                System.out.println("Opcion no valida.");
        }
    }

    public static void generarReporte(List<Habitacion> inventario, AdministradorSistema admS) {
        System.out.println("\n--- GENERACION DE REPORTES ---");
        if (admS.login("sys_user", "secure_pass")) {
            Reporte rep = admS.generarReporteOcupacion(inventario);
            rep.exportar();
            System.out.println("Contenido del Reporte: " + rep.getContenido());
        }
    }

    public static void mostrarEstadoHabitaciones(List<Habitacion> inventario) {
        System.out.println("\n--- ESTADO ACTUAL DE HABITACIONES ---");
        System.out.printf("%-10s %-15s %-15s %-15s %s\n", "NUMERO", "TIPO", "PRECIO (S/)", "ESTADO", "HUESPED");
        System.out.println("------------------------------------------------------------------");
        for (Habitacion h : inventario) {
            String huespedNombre = (h.getHuespedActual() != null) ? h.getHuespedActual().getNombre() : "N/A";
            System.out.printf("%-10d %-15s S/ %-12.2f %-15s %s\n", 
                h.getNumero(), h.getTipo(), h.getPrecioPorNoche(), h.getEstado(), huespedNombre
            );
        }
    }
}
