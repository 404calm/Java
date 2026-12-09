import java.io.Serializable;

public class Sala implements Serializable{
    private String nombre, tipo;
    private int id, capacidad;

    public Sala(String nombre, String tipo, int id, int capacidad){
        this.nombre = nombre;
        this.tipo = tipo;
        this.id = id;
        this.capacidad = capacidad;
    }

}
