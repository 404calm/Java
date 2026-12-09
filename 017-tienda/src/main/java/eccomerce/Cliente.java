package eccomerce;

public class Cliente {
    private String nombre, email, tlf, direccion;
    
    public Cliente(String nombre, String email, String tlf, String direccion){
        this.nombre = nombre;
        this.email = email;
        this.tlf = tlf;
        this.direccion = direccion;
    }
    //SETTERS
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public void setEmail(String email){
        this.email = email;
    }
    public void setTlf(String tlf){
        this.tlf = tlf;
    }
    public void setDireccion(String direccion){
        this.direccion = direccion;
    }
    //GETTERS
    public String getNombre(){
        return nombre;
    }
    public String getEmail(){
        return email;
    }
    public String getTlf(){
        return tlf;
    }
    public String getDireccion(){
        return direccion;
    }
    //METODOSPP
    @Override 
    public String toString(){
        String infoCliente = " Nombre:" + nombre + " Email:" + email + " Tlf:" + tlf + " Direccion:" + direccion;
        return infoCliente; 
    }
    
}
