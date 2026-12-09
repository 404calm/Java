public class Informes implements Comparable<Informes> {
    private Libro libro;
    private int cantidadPrestada;

    public Informes (Libro libro, int cantidadPrestada){
        this.libro = libro;
        this.cantidadPrestada =cantidadPrestada;
    }
    
    @Override
    public String toString(){
        return "Libro:" +libro + "/ Cantidad: " + cantidadPrestada;
    }
    public int compareTo(Informes informe){
        return informe.cantidadPrestada - this.cantidadPrestada;
    }
}
