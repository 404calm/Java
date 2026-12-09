import java.util.ArrayList;

public class LibretaDeDirecciones {
    private ArrayList<Contacto> contactos;

    public LibretaDeDirecciones(){
        this.contactos = new ArrayList<Contacto>();
    }
    //Setters
    public void setContacto(Contacto contacto){
        contactos.add(contacto);
    }
    //Getters
    public Contacto getContactoNombre(String nombreBuscar){
        for(Contacto c: contactos){
            if(c.getNombre().equalsIgnoreCase(nombreBuscar)){
                return c;
            }   
        } return null;
    }
    public Contacto getContactoTelefono(String telefonoBuscar){
        for (Contacto t:contactos){
            if(t.getTelefono() == telefonoBuscar){
                return t;
            }
        } return null;
    }
    //Metodos Propios
    public void eliminarContactoTelefono(String telefonoEliminar){
        for (Contacto t:contactos){
            if(t.getTelefono() == telefonoEliminar){
                contactos.remove(t);
            }
        }
    }
    public void eliminarContactoNombre(String nombreEliminar){
        for(Contacto n:contactos){
            if(n.getNombre().equalsIgnoreCase(nombreEliminar)){
                contactos.remove(n);
            }
        }
    }

    public void setLista(ArrayList<Contacto> contactos){
        this.contactos = contactos;
    }

    public ArrayList<Contacto> getLista(){
        return contactos;
    }

    @Override
    public String toString(){
        String listaDeContactos = "";
        for(Contacto l:contactos){
            listaDeContactos += l + "\n";
        }return listaDeContactos;
    }
    
}
