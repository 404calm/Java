public class Libro implements Comparable<Libro> {
    private Isbn codigo;
    private Autor autor;
    private String titulo;
    private int disponible = 1, prestado = 0;

    public Libro(Isbn codigo, Autor autor, String titulo, int disponible){
        this.codigo = codigo;
        this.autor = autor;
        this.titulo = titulo;
        this.disponible = disponible;
    }
    public void setDisponible(int disponible){
        this.disponible = disponible;
    }
    public String getAutorNombre(){
        return this.autor.getNombre();
    }
    public String getAutorApellido(){
        return this.autor.getApellido();
    }
    public int getDisponible(){
        return disponible;
    }
    public Isbn getIsbn(){
        return codigo;
    }
    public void setPrestado(int prestado){
        if (prestado > 0 && prestado <= disponible) {
            this.prestado += prestado;
            this.disponible = disponible - prestado;
        } else System.out.print("Error no se pueden prestar mas ejemplares de los disponibles");
    }
    public void setDevolver(int disponible){
        if(prestado > 0){
            this.prestado -= disponible;
            this.disponible += disponible;
        } else {
            System.out.print("Ese libro no pertenece a este biblioteca");
        }
    }
    public boolean consultaEjemplares(){
        return (prestado <= disponible);
    }
    @Override
    public int compareTo(Libro libro){
        boolean yaExiste = this.titulo.equalsIgnoreCase(libro.titulo);
        if (yaExiste){
            return 0;
        } else 
            return 1;
    }


    
}
