public class Autor {
    private String apellido, nombre;

    public Autor (String apellido, String nombre){
        this.apellido = apellido;
        this.nombre = nombre;
    }
    //SETTERS
    public void setApellido(String apellido){
        this.apellido = apellido;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    //GETTERS
    public String getApellido(){
        return apellido;
    }
    public String getNombre(){
        return nombre;
    }
    @Override
    public String toString(){
        return apellido + ", " + nombre;
    }
}
