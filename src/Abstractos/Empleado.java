package Abstractos;

import java.util.Date;

public abstract class Empleado {
    private String nombre; 
    private String apellido; 
    private String empleadoId; 
    private double salario;
    private String turno; 
    private String telefono; 
    private Date fechaContratacion; 
    private String correo; 

    public Empleado(String nombre, String apellido, String empleadoId, double salario, String turno, String telefono, Date fechaContratacion, String correo) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.empleadoId = empleadoId;
        this.salario = salario; 
        this.turno = turno; 
        this.telefono = telefono;
        this.fechaContratacion = fechaContratacion;
        this.correo = correo;
    }
    
    public abstract void mostrarRolDetallado(); 
    
    public void asignarTurno(String nuevoTurno) {
        this.turno = nuevoTurno;
        System.out.println("Turno asignado a " + nombre + " " + apellido + ": " + nuevoTurno);
    }
    
    public void registrarAsistencia(Date fecha) {
        System.out.println("Asistencia registrada para " + nombre + " el " + fecha.toString());
    }

    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getEmpleadoId() { return empleadoId; }
    public double getSalario() { return salario; }
    public String getTurno() { return turno; }
}