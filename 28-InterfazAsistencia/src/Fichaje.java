/*Sistema de fichaje (30 puntos)
Gestión de empleados (20 puntos)
Alta y baja de empleados
Asignación de identificadores únicos
Almacenamiento de datos básicos

Registro de entrada/salida
Validación de empleado
Captura automática de hora 

Cálculo de horas trabajadas
Generación de reportes por empleado
Resumen mensual en formato texto

Registro de empleados (nombre, ID, departamento)
Sistema de fichaje básico (entrada/salida)
Cálculo automático de horas trabajadas por día
Visualización del histórico de fichajes
Generación de informe básico de asistencia
Persistencia de datos entre ejecuciones
Validación de fichajes (evitar múltiples entradas/salidas)
*/

import java.io.Serializable;
import java.time.Duration;
import java.time.LocalDateTime;

public class Fichaje implements Serializable{
    private LocalDateTime horaEntrada;
    private LocalDateTime horaSalida;

    public Fichaje(LocalDateTime horaEntrada, LocalDateTime horaSalida){
        this.horaEntrada = horaEntrada;
        this.horaSalida = horaSalida;
    }
    public void setEntrada(LocalDateTime horaEntrada){
        this.horaEntrada = horaEntrada;
        this.horaSalida = null;
    }
    public void setSalida(LocalDateTime horaSalida){
        this.horaSalida = horaSalida;
    }

    public LocalDateTime getHoraEntrada(){
        return horaEntrada;
    }
    public LocalDateTime getHoraSalida(){
        return horaSalida;
    }

    public double getHorasTrabajadas(LocalDateTime horaEntrada, LocalDateTime horaSalida){
        Duration duracion = Duration.between(horaEntrada, horaSalida);
        double jornada = duracion.toMinutes()/60.0;
        return jornada;   
    }


}
