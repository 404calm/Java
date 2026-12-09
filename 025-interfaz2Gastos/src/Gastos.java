import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.*;

public class Gastos implements Serializable{
    private HashMap<String, ArrayList<Gasto>> listaDeGastos;
    private static final String ARCHIVO_DATOS ="gastos.dat";

    public Gastos(){
        listaDeGastos = new HashMap<>();
        cargarDatos();
    }

    //SETTERS
    public void agregarGasto(String concepto, String categoria, double cantidad, Date fecha){
        Gasto nuevoGasto = new Gasto(concepto, cantidad, fecha);
        if (!listaDeGastos.containsKey(categoria)){
            listaDeGastos.put(categoria, new ArrayList<>());
        }
        listaDeGastos.get(categoria).add(nuevoGasto);
    }

    //GETTERS
    public double getTotalCategoria(String categoria){
        double total = 0.0;
        ArrayList<Gasto> gastosCategoria = listaDeGastos.getOrDefault(categoria, new ArrayList<>());
        for(Gasto g : gastosCategoria){
            total += g.getCantidad();
        }
        return total;
    }

    public Map<String, Double> getTotalesCategorias(){
        Map<String, Double> totales = new HashMap<>();
        for (String categoria : listaDeGastos.keySet()){
            totales.put(categoria, getTotalCategoria(categoria));
        }
        return totales;
    }


    public ArrayList getGastosCategoria(String categoria){
        ArrayList<Gasto> gastosCategoria = listaDeGastos.getOrDefault(categoria, new ArrayList<>());
        return gastosCategoria;
    }

     public void guardarDatos(){
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO_DATOS))) {
            oos.writeObject(listaDeGastos);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    @SuppressWarnings("unchecked")
    public void cargarDatos(){
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARCHIVO_DATOS))) {
            listaDeGastos = (HashMap<String, ArrayList<Gasto>>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            listaDeGastos = new HashMap<>();
        }
        
    }
}
