public class Categoria implements Comparable<Categoria> {
    private String categoria;
    Teclado input = new Teclado();

    public Categoria(String categoria){
        this.categoria = categoria;
    }
    //SETTERS
    public void setCategoria(String categoria){
        this.categoria = categoria;
    }
    //GETTERS
    public String getCategoria(){
        return categoria;
    }
    //METODOS PROPIOS
    public void crearCategoria(){
        System.out.println("Cual es el nombre de la categoria?");
        setCategoria(input.leerString());
    }
    //COMPARADOR
    @Override
    public int compareTo(Categoria categoria){
        boolean yaExiste = this.getCategoria().equalsIgnoreCase(categoria.getCategoria());
        if(yaExiste){
            return 0;
        } else{
            return 1;
        }
    }
    public String toString(){
        String infoCategoria = categoria +"\n";
        return infoCategoria;
    }

    
}
