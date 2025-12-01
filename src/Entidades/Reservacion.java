package Entidades;

import java.util.Date;
import java.util.concurrent.TimeUnit;

public class Reservacion {
    private int reservaId; 
    private Date fechaLlegada; 
    private Date fechaSalida; 
    private String estado; 
    private int numeroHuespedes; 
    private Habitacion habitacionAsociada; 
    private Huesped huespedPrincipal;

    public Reservacion(int reservaId, Date fechaLlegada, Date fechaSalida, int numeroHuespedes, Habitacion habitacion, Huesped huesped) {
        this.reservaId = reservaId;
        this.fechaLlegada = fechaLlegada;
        this.fechaSalida = fechaSalida;
        this.numeroHuespedes = numeroHuespedes;
        this.estado = "Confirmada";
        this.habitacionAsociada = habitacion;
        this.huespedPrincipal = huesped;
    }
    
    public void confirmar() {
        if (this.estado.equals("Pendiente")) {
            this.estado = "Confirmada";
            System.out.println("Reserva #" + reservaId + " confirmada con exito.");
        }
    }

    public void cancelar() {
        if (!this.estado.equals("Cancelada")) {
            this.estado = "Cancelada";
            System.out.println("Reserva #" + reservaId + " cancelada. Disponibilidad de habitacion liberada.");
        }
    }

    public long calcularDiasEstancia() {
        long diff = fechaSalida.getTime() - fechaLlegada.getTime();
        long dias = TimeUnit.DAYS.convert(diff, TimeUnit.MILLISECONDS);
        return (dias > 0) ? dias : 1;
    }
    
    public int getReservaId() { return reservaId; }
    public Date getFechaLlegada() { return fechaLlegada; }
    public Date getFechaSalida() { return fechaSalida; }
    public Habitacion getHabitacionAsociada() { return habitacionAsociada; }
}