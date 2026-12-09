import java.io.*;
import java.util.*;

public class GestorRecetas {
    private TreeMap<String, TreeMap<String, Receta>> recetasXCategoria;
    private String archivo = "recetario.dat";

    public GestorRecetas (){
        recetasXCategoria = new TreeMap<>();
        cargarDatos();
    }

    /*Gestión de recetas (35 puntos)
Alta y modificación de recetas
Gestión de ingredientes y cantidades
Almacenamiento en archivo binario
Sistema de búsqueda (20 puntos)
Búsqueda por nombre
Filtrado por ingredientes
Búsqueda por categoría */
    public void agregarReceta(){

    }
    public void modificarReceta(){
        
    }
    public Receta buscarPorNombre(){
        return null;
    }
    public TreeMap<String, Receta> buscarPorCategoria(){
        return null;
    }
    public ArrayList<Receta> filtrarPorIngrediente(){
        return null;
    }
     @SuppressWarnings("unchecked")
    public void guardarDatos(){
        try(ObjectOutputStream archivoParaGuardar = new ObjectOutputStream(new FileOutputStream(archivo))){
            archivoParaGuardar.writeObject(recetasXCategoria);
        } catch (IOException e){
            e.printStackTrace();
        }
    }
    public void cargarDatos (){
        try (ObjectInputStream archivoPorCargar = new ObjectInputStream(new FileInputStream(archivo))){
            recetasXCategoria = (TreeMap<String, TreeMap<String, Receta>>) archivoPorCargar.readObject();
            } catch(IOException e){
                e.printStackTrace();
            }

    }
}
