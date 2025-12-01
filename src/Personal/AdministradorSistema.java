package Personal;

import Abstractos.Empleado; 
import Entidades.Habitacion; 
import Entidades.Reporte; 
import java.util.Date;
import java.util.List;

public class AdministradorSistema extends Empleado {
    private String usuarioId; 
    private String contrasena; 

    public AdministradorSistema(
            String nombre, String apellido, String empleadoId, 
            double salario, String turno, String telefono, 
            Date fechaContratacion, String correo,
            String usuarioId, String contrasena) {
        
        super(nombre, apellido, empleadoId, salario, turno, telefono, fechaContratacion, correo);
        this.usuarioId = usuarioId;
        this.contrasena = contrasena; 
    }

    @Override
    public void mostrarRolDetallado() { 
        System.out.println("Rol: Administrador de Sistema. Gestiona seguridad y reportes.");
    }
    
    public boolean login(String inputUsuarioId, String inputContrasena) {
        if (this.usuarioId.equals(inputUsuarioId) && this.contrasena.equals(inputContrasena)) {
            System.out.println("Acceso concedido al Administrador de Sistema.");
            return true;
        } else {
            System.err.println("Acceso denegado. Credenciales incorrectas.");
            return false;
        }
    }

    public Reporte generarReporteOcupacion(List<Habitacion> habitaciones) { 
        long totalHabitaciones = habitaciones.size();
        long ocupadas = habitaciones.stream()
            .filter(h -> h.getEstado().equals("Ocupado"))
            .count();
        
        double porcentaje = (totalHabitaciones > 0) ? (double) ocupadas / totalHabitaciones * 100 : 0.0;
        
        String contenido = String.format(
            "Total Habitaciones: %d. Ocupadas: %d. Porcentaje de Ocupacion: %.2f%%.", 
            totalHabitaciones, 
            ocupadas, 
            porcentaje
        );
        
        return new Reporte("Reporte Global de Ocupacion", contenido);
    }
    
    public void gestionarUsuarios() {
        System.out.println("El Administrador de Sistema esta gestionando las cuentas de usuarios.");
    }
}