package Personal;

import Abstractos.Empleado; 
import Entidades.*; 
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

public class Recepcionista extends Empleado {
    private List<String> idiomas;
    private int experienciaAnios; 

    public Recepcionista(
            String nombre, String apellido, String empleadoId, 
            double salario, String turno, String telefono, 
            Date fechaContratacion, String correo,
            List<String> idiomas, int experienciaAnios) {
        
        super(nombre, apellido, empleadoId, salario, turno, telefono, fechaContratacion, correo);
        this.idiomas = idiomas;
        this.experienciaAnios = experienciaAnios;
    }

    @Override
    public void mostrarRolDetallado() { 
        System.out.println("Rol: Recepcionista. Turno: " + getTurno() + ".");
        System.out.println("Idiomas: " + String.join(", ", idiomas) + ". Experiencia: " + experienciaAnios + " anios.");
    }
    
    public List<Habitacion> buscarHabitacionDisponible(List<Habitacion> inventario) {
        return inventario.stream()
                .filter(h -> h.getEstado().equals("Disponible"))
                .collect(Collectors.toList());
    }
    
    public void realizarCheckIn(Habitacion habitacion, Huesped huesped) { 
        if (habitacion.getEstado().equals("Disponible")) {
            habitacion.ocupar(huesped); 
            System.out.println("Check-in exitoso. Llaves entregadas para H-" + habitacion.getNumero());
        } else {
            System.err.println("ERROR: La habitacion " + habitacion.getNumero() + " no esta disponible para check-in.");
        }
    }

    public void realizarCheckOut(Habitacion habitacion, Reservacion reserva) { 
        if (habitacion.getEstado().equals("Ocupado")) {
            Boleta boleta = cobrar(habitacion, reserva); 
            System.out.println(boleta.generarDetalle());
            
            habitacion.liberar(); 
            System.out.println("Check-out exitoso para H-" + habitacion.getNumero() + ".");
        } else {
            System.err.println("ERROR: La habitacion " + habitacion.getNumero() + " no esta ocupada para realizar check-out.");
        }
    }

    public Boleta cobrar(Habitacion habitacion, Reservacion reserva) { 
        long diasEstancia = reserva.calcularDiasEstancia();
        
        double total = habitacion.calcularCostoTotal(diasEstancia);
        
        double subtotalHabitacion = diasEstancia * habitacion.getPrecioPorNoche();
        double subtotalServicios = total - subtotalHabitacion;
        
        return new Boleta((int) (Math.random() * 10000) + 1000, subtotalHabitacion, subtotalServicios, total);
    }
}