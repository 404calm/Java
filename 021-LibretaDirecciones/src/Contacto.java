import java.io.Serializable;

public class Contacto implements Serializable{
    private String nombre, telefono;

    public Contacto(String nombre, String telefono) throws Excepcion{
        this.nombre = nombre;
        setTelefono(telefono);
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public void setTelefono(String telefono) throws Excepcion{
        if (telefono.length() != 9) {
            throw new Excepcion("El telefono tiene que tener 9 digitos.");
        }
        this.telefono = telefono;
    }
    

    public String getNombre(){
        return nombre;
    }
    public String getTelefono(){
        return telefono;
    }

    @Override
    public String toString(){
        String infoContacto = "Nombre: " + nombre + " -Telefono: " + telefono;
        return infoContacto;
    }
}
