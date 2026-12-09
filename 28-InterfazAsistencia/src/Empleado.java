import java.io.Serializable;

public class Empleado implements Serializable{
    private int id;
    private String nombre, departamento;

    public Empleado(int id, String nombre, String departamento){
        this.id = id;
        this.nombre = nombre;
        this.departamento = departamento;
    }
    //SETTERS
    public void setId(int id){
        this.id = id;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public void setDepartamento(String departamento){
        this.departamento = departamento;
    }
    //GETTERS
    public int getId(){
        return id;
    }
    public String getNombre(){
        return nombre;
    }
    public String getDepartamento(){
        return departamento;
    }
    //METODOS PROPIOS
}