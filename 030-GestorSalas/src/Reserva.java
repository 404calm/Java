import java.io.Serializable;
import java.time.LocalDateTime;

public class Reserva implements Serializable{
    private String usuario;
    private LocalDateTime horaInicio, horaFin;

    public Reserva(String usuario, LocalDateTime horaInicio, LocalDateTime horaFin){
        this.usuario = usuario;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
    }
    public LocalDateTime getHoraInicio(){
        return horaInicio;
    }
    public LocalDateTime getHoraFin(){
        return horaFin;
    }

}
