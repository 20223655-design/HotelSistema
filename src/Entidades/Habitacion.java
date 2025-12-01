package Entidades;

import java.util.ArrayList;
import java.util.List;

public class Habitacion {
    private int numero;
    private String tipo;
    private double precioPorNoche;
    private int capacidad;
    private String estado; // "Disponible", "Ocupada", "Mantenimiento"
    private Huesped huespedActual;
    private List<ServiciosAdicionales> servicios;

    public Habitacion(int numero, String tipo, double precioPorNoche, int capacidad) {
        this.numero = numero;
        this.tipo = tipo;
        this.precioPorNoche = precioPorNoche;
        this.capacidad = capacidad;
        this.estado = "Disponible";
        this.huespedActual = null;
        this.servicios = new ArrayList<>();
    }

    // ────────── Getters ──────────
    public int getNumero() { return numero; }
    public String getTipo() { return tipo; }
    public double getPrecioPorNoche() { return precioPorNoche; }
    public int getCapacidad() { return capacidad; }
    public String getEstado() { return estado; }
    public Huesped getHuespedActual() { return huespedActual; }
    public List<ServiciosAdicionales> getServicios() { return servicios; }
    public List<ServiciosAdicionales> getServiciosActuales() { return servicios; }

    // ────────── Check-in / Check-out ──────────
    public void ocupar(Huesped h) {
        this.huespedActual = h;
        this.estado = "Ocupada";
    }

    public void liberar() {
        this.huespedActual = null;
        this.estado = "Disponible";
        this.servicios.clear();
    }

    public void agregarServicio(ServiciosAdicionales s) {
        this.servicios.add(s);
    }

    // ────────── Métodos de gestión ──────────
    public void establecerPrecio(double precio) {
        this.precioPorNoche = precio;
    }

    public void marcarEnMantenimiento() {
        this.estado = "Mantenimiento";
        this.huespedActual = null;
        this.servicios.clear();
    }

    // ────────── Cálculo de costos ──────────
    public double calcularCostoTotal(long dias) {
        double totalHabitacion = precioPorNoche * dias;
        double totalServicios = servicios.stream().mapToDouble(ServiciosAdicionales::facturar).sum();
        return totalHabitacion + totalServicios;
    }

    // ────────── Método para mostrar información completa ──────────
    public String mostrarInfo() {
        StringBuilder sb = new StringBuilder();
        sb.append("Habitación #").append(numero)
          .append(" | Tipo: ").append(tipo)
          .append(" | Precio: S/").append(precioPorNoche)
          .append(" | Capacidad: ").append(capacidad)
          .append(" | Estado: ").append(estado)
          .append("\nServicios:\n");
        if (servicios.isEmpty()) {
            sb.append(" - Ninguno\n");
        } else {
            for (ServiciosAdicionales s : servicios) {
                sb.append(" - ").append(s.getNombre()).append(" S/").append(s.facturar()).append("\n");
            }
        }
        return sb.toString();
    }
}
