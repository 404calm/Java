import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.*;

public class ArchivoCategorias {
    private String nombre; 
    private Categorias categoriasGuardar;

    public ArchivoCategorias(String nombre, Categorias categorias){
        this.nombre = nombre;
        this.categoriasGuardar = categorias;
    }
    public void guardarArchivoCategorias(){
        try{BufferedWriter indiceCategorias = new BufferedWriter(new FileWriter(nombre));
            for (int i= 0; i< categoriasGuardar.size(); i++){
                cate
            }
        }
        catch Exception (e);
    } 


    
    
    
}
