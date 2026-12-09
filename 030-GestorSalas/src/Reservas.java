import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.*;


public class Reservas implements Serializable{
    private Sala sala;
    private List<Reserva> reservas;

    public Reservas(){
        this.sala = sala;
        this.reservas = new ArrayList<>();
    }
    ///setters
    /// getters
    public Sala getSala(){
        return sala;
    }
    public List<Reserva> getReservas(){
        return reservas;
    }
    /// metodos propios
    public void reservar(LocalDateTime horaInicio, LocalDateTime horaFin){
        
    }
    
}
