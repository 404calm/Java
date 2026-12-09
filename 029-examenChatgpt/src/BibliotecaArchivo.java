import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class BibliotecaArchivo implements Serializable {
    private static final String ARCHIVO = "biblioteca.dat";
    private HashMap<Integer, Object[]> libros;
    private ArrayList<Object[]> prestamos;

    public BibliotecaArchivo() {
        libros = new HashMap<>();
        prestamos = new ArrayList<>();
    }

    public HashMap<Integer, Object[]> getLibros() {
        return libros;
    }

    public ArrayList<Object[]> getPrestamos() {
        return prestamos;
    }

    public void anyadirLibro(String titulo, String genero, int anyo){
        guardarDatos();
    }

    public Object[][] obtenerLibros(){

        return null;
    }

    private int siguienteIdLibro(){
        if (libros.isEmpty()){
            return 1;
        }
        return Collections.max(libros.keySet()) +1;
    }

    private int siguienteIdPrestamo(){
        if (prestamos.isEmpty()){
            return 1;
        }
        Object[] ultimo = prestamos.getLast();
        return 1;
    }

    public boolean estaDisponible(int idLibro){
        return true;
    }

    public void registrarPrestamo(String socio, String dni, int idLibro, int dias){
        guardarDatos();

    }

    public void devolverLibro(int idLibro){
        guardarDatos();

    }

    @SuppressWarnings("unchecked")
    public void cargarDatos() {

    try (ObjectInputStream ois =
            new ObjectInputStream(
                    new FileInputStream(ARCHIVO))) {

        BibliotecaArchivo datos =
                (BibliotecaArchivo) ois.readObject();

        libros = datos.getLibros();
        prestamos = datos.getPrestamos();

    } catch (IOException | ClassNotFoundException e) {

        libros = new HashMap<>();
        prestamos = new ArrayList<>();
    }
}
    
    public void guardarDatos() {

    BibliotecaArchivo datos = new BibliotecaArchivo();

    datos.getLibros().putAll(libros);
    datos.getPrestamos().addAll(prestamos);

    try (ObjectOutputStream oos =
            new ObjectOutputStream(
                    new FileOutputStream(ARCHIVO))) {

        oos.writeObject(datos);

    } catch (IOException e) {
        e.printStackTrace();
    }
}
    
}
