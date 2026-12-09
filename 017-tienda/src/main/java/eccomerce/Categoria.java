package eccomerce;

public class Categoria {
    private int id;
    private String nombre, descripcion; 
    
    public Categoria (int id, String nombre, String descripcion){
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }
    //SETTERS
    public void setId(int id){
        this.id = id;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public void setDescrpicion(String descripcion){
        this.descripcion = descripcion;
    }
    //GETTERS
    public int getId(){
        return id;
    }
    public String getNombre(){
        return nombre;
    }
    public String getDescripcion(){
        return descripcion;
    }
    //METODOSPP
    @Override
    public String toString(){
        String infoCategoria = "Id:" + id + " Nombre:" + nombre + " Descripcion:"+ descripcion;
        return infoCategoria;
    }
}
