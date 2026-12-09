package eccomerce;

import java.util.ArrayList;

public class Clientes {
    private ArrayList<Cliente> listaDeClientes;
    
    public Clientes(){
        listaDeClientes = new ArrayList<>();
    }
    @Override
    public String toString(){
        String infoListaDeClientes = "";
        for(Cliente c:listaDeClientes){
            infoListaDeClientes += c +"\n";
        }
        return infoListaDeClientes;
    }
}

