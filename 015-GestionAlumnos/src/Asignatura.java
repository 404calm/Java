/*Atributos:
nombre: String que representa el nombre de la asignatura.
Métodos:
Constructor para inicializar los atributos.
Métodos get y set para cada atributo. */
public class Asignatura {
    private String nombre;

    public Asignatura(String nombre){
        this.nombre = nombre;
    }
    //Setters
    public void setAsignaturaNombre(String nombre){
        this.nombre = nombre;
    }
    //Getters
    public String getAsignaturaNombre(){
        return nombre;
    }
}