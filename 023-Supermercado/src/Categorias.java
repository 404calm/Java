import java.util.*;
public class Categorias {
    Categoria nuevaCategoria;
    Teclado input = new Teclado();

    private List<Categoria> listadoCategorias;
    

    public Categorias(){
        listadoCategorias = new ArrayList<>();
    }

    //SETTERS
    public void agregarCategoria(Categoria categoria){
        if(listadoCategorias.contains(categoria)){
            System.out.print("Esta categoria ya existe");
        } else {
            listadoCategorias.add(categoria);
        }
    }
    //GETTERS
    public void getCategorias(){
        for(int i = 0; i < listadoCategorias.size(); i++){
            System.out.print((i + 1) + ". " + listadoCategorias.get(i));
        }
    }
    //METODOS ESPECIALES
    public int size(){
        return listadoCategorias.size();
    }
    public Categoria get(int i){
        return listadoCategorias.get(i);
    }
}

