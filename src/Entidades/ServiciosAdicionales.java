package Entidades;

import java.util.Date;

public class ServiciosAdicionales {
    private int servicioId; 
    private String tipo; // nombre del servicio
    private double costo; 
    private Date fechaUso; 

    public ServiciosAdicionales(int servicioId, String tipo, double costo, Date fechaUso) {
        this.servicioId = servicioId;
        this.tipo = tipo;
        this.costo = costo;
        this.fechaUso = fechaUso;
    }
    
    // Devuelve el costo para facturación
    public double facturar() { 
        return this.costo;
    }
    
    // Getter del tipo (nombre) del servicio
    public String getTipo() { 
        return tipo; 
    }

    // Nuevo getter de nombre para compatibilidad con Habitacion.mostrarInfo()
    public String getNombre() {
        return tipo;
    }

    // Opcional: getters adicionales
    public int getServicioId() { return servicioId; }
    public Date getFechaUso() { return fechaUso; }
    public double getCosto() { return costo; }
}
