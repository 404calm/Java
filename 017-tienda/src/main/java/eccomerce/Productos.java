package eccomerce;

import java.util.ArrayList;

public class Productos {
    private ArrayList<Producto> inventario;
    
    public Productos(){
        inventario = new ArrayList<>();
    }
    @Override
    public String toString(){
        String infoInventario = "";
        for(Producto p:inventario){
            infoInventario += p +"\n";
        }
        return infoInventario;
    }
    
}
