import java.util.*;
public class Productos {
    Producto nuevoProducto;
    Teclado input = new Teclado();

    private List<Producto> listadoProductos;

    public Productos(){
        listadoProductos = new ArrayList<>();
    }
    //SETTERS
    public void agregarProductos(){
        nuevoProducto = new Producto(null, null, 0, 0);
        nuevoProducto.crearProducto();
        listadoProductos.add(nuevoProducto);
    }
    //GETTERS
    public void getProductos(){
        for(int i = 0; i < listadoProductos.size(); i++){
            System.out.print((i + 1) + ". " + listadoProductos.get(i));
        }
    }
}

