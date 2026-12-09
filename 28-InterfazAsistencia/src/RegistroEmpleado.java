import java.util.*;
import java.io.Serializable;
import java.time.LocalDateTime;

public class RegistroEmpleado implements Serializable {
    private Empleado empleado;
    private List<Fichaje> fichajes;

    public RegistroEmpleado(Empleado empleado) {
        this.empleado = empleado;
        this.fichajes = new ArrayList<>();
    }

    public Empleado getEmpleado() {
        return empleado;
    }

    public List<Fichaje> getFichajes() {
        return fichajes;
    }

    public void fichar() {
    LocalDateTime ahora = LocalDateTime.now();

    if (fichajes.isEmpty()) {
        fichajes.add(new Fichaje(ahora, null));
        return;
    }
    Fichaje ultimo = fichajes.getLast();
    
    if (ultimo.getHoraSalida() == null && (ultimo.getHorasTrabajadas(ultimo.getHoraEntrada(), ahora) <= 12.0)) {
        ultimo.setSalida(ahora);
    } else {
        fichajes.add(new Fichaje(ahora, null));
    }
}

}