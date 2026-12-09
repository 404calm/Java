import java.util.ArrayList;
import java.util.HashMap;

public class Prestamos {
    private HashMap<Libro, Integer> listaPrestamos;

    public Prestamos(){
        listaPrestamos = new HashMap<>();
    }
    public void registrarPrestamo(Libro libro){
        if (listaPrestamos.containsKey(libro)) {
            int cantidad= listaPrestamos.get(libro) +1;
            listaPrestamos.put(libro, cantidad);
        } else listaPrestamos.put(libro, 1);

    }
    public void generarInforme(){
        ArrayList<Informes> masPrestados = new ArrayList<>();
        for(Libro libro: listaPrestamos.keySet()){
            int cantidad = listaPrestamos.get(libro);
            masPrestados.add(new Informes(libro, cantidad));
        }
        masPrestados.sort(null);
        for(int i = 0; i< masPrestados.size(); i++ ){
            System.out.print(masPrestados.get(i));
        }
    }


    
}
