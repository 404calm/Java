
import java.util.ArrayList;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class GestorDeArchivo {
    private String archivoLibreta = "libreta.bin";

    public void escribirLibreta(ArrayList<Contacto> contactos) throws Exception{

        ObjectOutputStream writeLibreta = new ObjectOutputStream(new FileOutputStream(archivoLibreta));
        for(Contacto w:contactos){
            writeLibreta.writeObject(w);
        } 
        writeLibreta.close();
    }

    public ArrayList<Contacto> leerLibreta(){
        ArrayList<Contacto> libretaCargada = new ArrayList<>();
        try (ObjectInputStream readLibreta = new ObjectInputStream(new FileInputStream(archivoLibreta))){
            while (true) {
                Contacto contacto = (Contacto)readLibreta.readObject();
                libretaCargada.add(contacto);
            }
        } catch (Exception e) {
        } return libretaCargada;

    }
}
