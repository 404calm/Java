package eccomerce;

import java.util.ArrayList;

public class Pedidos {
    private ArrayList<Pedido> listaDePedidos;
    
    public Pedidos(){
        listaDePedidos = new ArrayList<>();
    }
    @Override
    public String toString(){
        String infoListaDePedidos = "";
        for(Pedido q:listaDePedidos){
            infoListaDePedidos += q +"\n";
        }
        return infoListaDePedidos;
    }
}

