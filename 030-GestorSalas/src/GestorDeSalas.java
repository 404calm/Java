import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Date;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;


public class GestorDeSalas implements Serializable{
    private Map<Integer, Reservas> gestorReservas;
    private static final String ARCHIVO_DATOS = "salas.dat";

    public GestorDeSalas(){
        gestorReservas = new HashMap<>();
        cargarDatos();
    }

    public void addSala(){
        int nuevoId = getLastId()+1;
        Sala nuevaSala = new Sala("carlos", "carlos", nuevoId, 5);
        Reservas nuevalistReservas = new Reservas();
        if(!gestorReservas.containsKey(nuevaSala)){
            gestorReservas.put(nuevoId, nuevalistReservas);
            guardarDatos();
            cargarDatos();
        }

    
    }
    public void deleteSala(int id){
        if(gestorReservas.containsKey(id)){
            gestorReservas.remove(id);
        }

    }
    public boolean salaExiste(int id){
        if(!gestorReservas.containsKey(id)){
            return false;
        } else 
            return true;
    }
    public boolean salaDisponible(Sala sala, LocalDateTime horaInicio, LocalDateTime horaFin){
        gestorReservas.get(sala);

        return true;
    }
    public void deleteReserva(){

    }
    public List<Reserva> getReservas(int id){
        return gestorReservas.get(id).getReservas();
    }
    public List<Reserva> getReservasFecha(Date fecha){
        return null;

    }
    public double getTotalHorasSala(int id){
        gestorReservas.get(id).getReservas();
        double totalHoras= 0;
        return totalHoras;

    }
    public Map<Sala, List<Reserva>> getInformeSemanal(){
        return null;

    }

    public Integer getLastId(){
        return 1;
    }


    @SuppressWarnings("unchecked")
    private void cargarDatos() {
        ObjectInputStream ois = null;
        try {
            ois = new ObjectInputStream(new FileInputStream(ARCHIVO_DATOS));
            gestorReservas = (Map<Integer, Reservas>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            gestorReservas = new HashMap<>();
        } finally {
            if (ois != null) {
                try {
                    ois.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
    
    private void guardarDatos() {
        ObjectOutputStream oos = null;
        try {
            oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO_DATOS));
            oos.writeObject(gestorReservas);
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (oos != null) {
                try {
                    oos.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
    

