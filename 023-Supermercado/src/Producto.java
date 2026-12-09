public class Producto implements Comparable<Producto>{
    Teclado input = new Teclado();
    private Codigo codigo;
    private int stock;
    private String nombre;
    private double precio;

    public Producto(Codigo codigo, String nombre, int stock, double precio) {
        this.codigo = new Codigo();
        this.nombre = nombre;
        this.stock = stock;
        this.precio = precio;
    }

    // SETTERS
    public void setCodigo(Codigo codigo) {
        this.codigo = new Codigo();
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    // GETTERS
    public Codigo getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getStock() {
        return stock;
    }

    public double getPrecio() {
        return precio;
    }

    // METODOS PROPIOS
    public void crearProducto() {
        setCodigo(codigo);
        System.out.println("Nombre del Producto: ");
        setNombre(input.leerString());
        System.out.println("Stock del Prodcuto: ");
        setStock(input.leerInt());
        System.out.println("Precio del Producto: ");
        setPrecio(input.leerDouble());
    }

    @Override
    public int compareTo(Producto producto){
        boolean yaExiste = (this.getNombre().equalsIgnoreCase(producto.getNombre()));
        if(yaExiste){
            return 0;
        } else{
            return 1;
        }
    }

}
