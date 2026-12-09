
import java.util.HashMap;

public class Inventario {
    Teclado input = new Teclado();

    private Categorias nuevoListadoDeCategorias = new Categorias();
    private HashMap<Categoria, Productos> inventario;

    public Inventario(){
        inventario = new HashMap<>();
    }
    public void nuevaCategoria(){
        Categoria categoria = new Categoria(null);
        categoria.crearCategoria();
        Productos nuevoListadoDeProductos = new Productos();
        nuevoListadoDeCategorias.agregarCategoria(categoria);
        inventario.put(categoria, nuevoListadoDeProductos);
    }
    public void sumarProductoAlInventario(){
        System.out.println("====LISTADO DE CATEGORIAS====");
        for(int i = 0; i < nuevoListadoDeCategorias.size(); i++){
            System.out.print((i + 1) + ". " + nuevoListadoDeCategorias.get(i));
        }
        System.out.println("A que categoria deseas añadir el producto?");
        int i = input.leerInt()-1;
        Categoria categoriaAbierta = nuevoListadoDeCategorias.get(i);
        if(!inventario.containsKey(categoriaAbierta)){
            inventario.put(categoriaAbierta, new Productos());
        }
        inventario.get(categoriaAbierta).agregarProductos();
    }
    
}
