package Entidades;

import java.util.Date;

public class Boleta {
    private int boletaId; 
    private Date fechaEmision; 
    private double subtotalHabitacion; 
    private double subtotalServicios; 
    private double totalPagar; 

    public Boleta(int boletaId, double subtotalHabitacion, double subtotalServicios, double totalPagar) {
        this.boletaId = boletaId;
        this.fechaEmision = new Date(); 
        this.subtotalHabitacion = subtotalHabitacion;
        this.subtotalServicios = subtotalServicios;
        this.totalPagar = totalPagar;
    }

    public String generarDetalle() { 
        return String.format(
            "\n*** BOLETA DE PAGO #%d (Fecha: %s) ***\n" +
            "Detalle de Cargos:\n" +
            "  Subtotal Alojamiento: S/ %.2f PEN\n" + 
            "  Subtotal Servicios:   S/ %.2f PEN\n" + 
            "---------------------------------\n" +
            "TOTAL A PAGAR:        S/ %.2f PEN", 
            boletaId, 
            fechaEmision.toString(), 
            subtotalHabitacion, 
            subtotalServicios, 
            totalPagar
        );
    }
}