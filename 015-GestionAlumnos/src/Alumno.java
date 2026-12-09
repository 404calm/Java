/*Atributos:
nombre: String que representa el nombre del alumno.
curso: String que indica el curso en el que está inscrito el alumno.
notas: HashMap<Asignatura, Double> donde la clave es el objeto de la asignatura y el valor es la nota obtenida.
Métodos:
Constructor para inicializar los atributos.
Métodos get y set para cada atributo.
Métodos para añadir, modificar y eliminar notas de asignaturas.*/

import java.util.HashMap;

public class Alumno {
    private String nombre, curso;
    private HashMap<Asignatura, Double> boletin;

    public Alumno(String nombre, String curso, HashMap<Asignatura,Double> boletin){
        this.nombre = nombre;
        this.curso = curso;
        this.boletin = new HashMap<Asignatura, Double>();
    }
    //Setters
    public void setAlumnoNombre(String nombre){
        this.nombre = nombre;
    }
    public void setAlumnoCurso(String curso){
        this.curso = curso;
    }
    public void setNotas(String asignaturaNombre, double nota){
        boletin.put(new Asignatura(asignaturaNombre), nota);
    }

    //Getters
    public String getAlumnoNombre(){
        return nombre;
    }
    public String getAlumnoCurso(){
        return curso;
    }
    public HashMap<Asignatura, Double> getBoletin(){
        return boletin;
    }
    //Metodos Propios
    public void agregarNota(Asignatura asignatura, double nota){
        if(boletin.containsKey(asignatura)){
            boletin.replace(asignatura, nota);
        } else{
            boletin.put(asignatura, nota);
        }
    }
    public void modificarNota(Asignatura asignatura, double nota) throws ErrorInvalidoExcepcion{
        if(!boletin.containsKey(asignatura)){
            throw new ErrorInvalidoExcepcion("El alumno no esta matriculado en la asignatura.");
        } else {
            boletin.replace(asignatura, nota);
        }
    }
    public void eliminarNota(Asignatura asignatura) throws ErrorInvalidoExcepcion{
        if(!boletin.containsKey(asignatura)){
            throw new ErrorInvalidoExcepcion("El alumno no esta matriculado en la asignatura.");
        } else {
            boletin.replace(asignatura, null);
        }
    }
    @Override 
    public String toString(){
        String info = "Nombre: " + nombre + "\n Curso: " + curso + "\n" + boletin;
        return info;
    }
}
