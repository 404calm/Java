package eccomerce;

public class Producto implements Comparable<Producto>{
    private String nombre, descripcion;
    private double precio;
    private int stock;
    private Categoria categoria;

    public Producto(String nombre, String descripcion, double precio, int stock, Categoria categoria){
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.stock = stock;
        this.categoria = categoria;
    }
    //SETTERS
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public void setDescrpicion(String descripcion){
        this.descripcion = descripcion;
    }
    public void setPrecio(double precio){
        this.precio = precio;
    }
    public void setStock(int stock){
        this.stock = stock;
    }
    public void setCategoria(Categoria categoria){
        this.categoria = categoria;
    }
    //GETTTERS
    public String getNombre(){
        return nombre;
    }
    public String getDescripcion(){
        return descripcion;
    }
    public double getPrecio(){
        return precio;
    }
    public int getStock(){
        return stock;
    }
    public Categoria getCategoria(){
        return categoria;
    }
    //METODOSPP
    @Override
    public String toString(){
        String infoProducto = " Nombre: " + nombre + " Descripcion: " + descripcion + " Precio: " + precio + " Stock: " + stock + " Categoria: " + categoria;
        return infoProducto;
    }
    @Override
    public int compareTo(Producto producto){
        if(this.nombre.equals(producto.getNombre())){
        return 0;
        } else
        return 1;
    }


    
}
