package Personal;

import Abstractos.Empleado; 
import Entidades.Habitacion; 
import java.util.Date;

public class AdministradorGerencial extends Empleado {
    private String nivelAcceso; 

    public AdministradorGerencial(
            String nombre, String apellido, String empleadoId, 
            double salario, String turno, String telefono, 
            Date fechaContratacion, String correo,
            String nivelAcceso) {
        
        super(nombre, apellido, empleadoId, salario, turno, telefono, fechaContratacion, correo);
        this.nivelAcceso = nivelAcceso;
    }

    @Override
    public void mostrarRolDetallado() { 
        System.out.println("Rol: Administrador Gerencial. Nivel de Acceso: " + nivelAcceso + ".");
    }
    
    public void gestionarPrecioHabitacion(Habitacion habitacion, double precio) { 
        habitacion.establecerPrecio(precio);
        System.out.println("El Admin. Gerencial " + getNombre() + " ajusto el precio de H-" + habitacion.getNumero());
    }
    
    public void programarMantenimiento(Habitacion habitacion) { 
        habitacion.marcarEnMantenimiento();
        System.out.println("El Admin. Gerencial " + getNombre() + " programo Mantenimiento para H-" + habitacion.getNumero());
    }

    public String auditarEstado(Habitacion habitacion) { 
        String informe = String.format(
            "*** Informe de Auditoria - Habitacion #%d ***\n" +
            "Estado Actual: %s\n" +
            "Precio por Noche: S/ %.2f PEN\n" +
            "Capacidad Maxima: %d personas\n" +
            "Servicios pendientes de cobro: %d items\n",
            habitacion.getNumero(),
            habitacion.getEstado(),
            habitacion.getPrecioPorNoche(),
            habitacion.getCapacidad(),
            habitacion.getServiciosActuales().size()
        );
        return informe;
    }
}
