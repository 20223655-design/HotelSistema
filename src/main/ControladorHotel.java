package main;

import Entidades.Habitacion;
import Entidades.Huesped;
import Entidades.ServiciosAdicionales;
import Entidades.Reservacion;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class ControladorHotel {

    private List<Habitacion> inventario;

    public ControladorHotel() {
        this.inventario = new ArrayList<>();
    }

    // Getter del inventario
    public List<Habitacion> getInventario() {
        return inventario;
    }

    // Registrar habitación
    public void registrarHabitacion(Habitacion h) {
        inventario.add(h);
    }

    // Realizar Check-In
    public void realizarCheckIn(Habitacion hab, Huesped huesped, Date fechaLlegada, Reservacion res) {
        hab.ocupar(huesped);

    }

    // Realizar Check-Out
    public double realizarCheckOut(Habitacion hab, Date fechaLlegada) {
        if (hab.getHuespedActual() == null) return 0.0;

        Date fechaSalida = new Date();
        long diff = fechaSalida.getTime() - fechaLlegada.getTime();
        long dias = (diff / (1000 * 60 * 60 * 24)) + 1;

        double totalHabitacion = hab.calcularCostoTotal(dias);

        // Total de servicios adicionales
        double totalServicios = hab.getServicios().stream()
                                 .mapToDouble(ServiciosAdicionales::facturar)
                                 .sum();

        double totalAPagar = totalHabitacion + totalServicios;

        // Liberar habitación
        hab.liberar();

        return totalAPagar;
    }

    // Agregar servicio adicional a una habitación ocupada
    public boolean agregarServicio(Habitacion hab, ServiciosAdicionales servicio) {
        if (hab.getEstado().equals("Ocupada")) {
            hab.agregarServicio(servicio);
            return true;
        }
        return false;
    }

    // Obtener lista de habitaciones ocupadas
    public List<Habitacion> getHabitacionesOcupadas() {
        List<Habitacion> ocupadas = new ArrayList<>();
        for (Habitacion h : inventario) {
            if (h.getEstado().equals("Ocupada")) {
                ocupadas.add(h);
            }
        }
        return ocupadas;
    }

    // Obtener lista de habitaciones disponibles
    public List<Habitacion> getHabitacionesDisponibles() {
        List<Habitacion> libres = new ArrayList<>();
        for (Habitacion h : inventario) {
            if (h.getEstado().equals("Disponible")) {
                libres.add(h);
            }
        }
        return libres;
    }
}
