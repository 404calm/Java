import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Date;

public class Gastos implements Serializable {
    private HashMap<String, ArrayList<Gasto>> gastosPorCategoria;
    private static final String ARCHIVO_DATOS = "gastos.dat";

    public Gastos() {
        gastosPorCategoria = new HashMap<>();
        cargarDatos();
    }

    public void agregarGasto(String categoria, String concepto, Date fecha, double cantidad) {
        Gasto nuevoGasto = new Gasto(categoria, concepto, fecha, cantidad);

        if (!gastosPorCategoria.containsKey(categoria)) {
            gastosPorCategoria.put(categoria, new ArrayList<>());
        }
        gastosPorCategoria.get(categoria).add(nuevoGasto);
        guardarDatos();
    }
    
    public double getTotalCategoria(String categoria){
        double total = 0;
        ArrayList<Gasto> gastos = gastosPorCategoria.getOrDefault(categoria, new ArrayList<>());
        for(Gasto g : gastos){
            total += g.getCantidad();
        }
        return total;
    }

    public ArrayList<Gasto> getGastosCategoria(String categoria){
        ArrayList<Gasto> gastosCategoria = gastosPorCategoria.getOrDefault(categoria, new ArrayList<>());
        return gastosCategoria;
    }

    public Map<String, Double> getTotalesCategorias(){
        Map<String, Double> totales = new HashMap<>();
        for (String categoria : gastosPorCategoria.keySet()){
            totales.put(categoria, getTotalCategoria(categoria));
        }
        return totales;
    }
    @SuppressWarnings("unchecked")
    private void cargarDatos() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARCHIVO_DATOS))) {
            gastosPorCategoria = (HashMap<String, ArrayList<Gasto>>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            gastosPorCategoria = new HashMap<>();
        }
    }
    
    private void guardarDatos() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO_DATOS))) {
            oos.writeObject(gastosPorCategoria);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
