package Entidades;

import java.util.Date;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public class Huesped {
    private String nombre; 
    private String apellido; 
    private String dni; 
    private String telefono; 
    private String email; 
    private List<ServiciosAdicionales> serviciosAdicionales; // ← NUEVO

    // Constructor modificado
    public Huesped(String nombre, String apellido, String dni, String telefono, String email) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.telefono = telefono;
        this.email = email;
        this.serviciosAdicionales = new ArrayList<>(); // inicializamos la lista
    }

    // Método para solicitar un servicio adicional en la habitación
    public void solicitarServicio(Habitacion habitacion) {
        if (habitacion.getHuespedActual() == null || !habitacion.getHuespedActual().getDni().equals(this.dni)) {
            System.err.println("ERROR: El huésped " + nombre + " no está asociado a la habitación " + habitacion.getNumero());
            return;
        }

        // Simulación de un servicio
        String tipoServicio = "Room Service (Cena)";
        double costoServicio = 45.00;

        ServiciosAdicionales servicio = new ServiciosAdicionales(
            new Random().nextInt(1000) + 100, // ID aleatorio
            tipoServicio,
            costoServicio,
            new Date() // Fecha de solicitud
        );

        habitacion.agregarServicio(servicio); // asumimos que Habitacion tiene este método
        this.serviciosAdicionales.add(servicio); // ← agregamos el servicio a la lista del huésped

        System.out.println("Huésped " + nombre + " solicitó el servicio: " + tipoServicio +
                           " (S/ " + String.format("%.2f", costoServicio) + " cargado).");
    }

    // Getters y setters
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getDni() { return dni; }
    public String getTelefono() { return telefono; }
    public String getEmail() { return email; }
    public List<ServiciosAdicionales> getServiciosAdicionales() { return serviciosAdicionales; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public void setDni(String dni) { this.dni = dni; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public void setEmail(String email) { this.email = email; }
}
