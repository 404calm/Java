import java.util.ArrayList;

public class Biblioteca {
    static Teclado input = new Teclado();
    static ArrayList<Libro> catalogo;
    static private Prestamos prestamos;

    public Biblioteca(){
        catalogo = new ArrayList<>();
        prestamos = new Prestamos();
    }
    public static void main(String[] args) throws Exception {
        int opc= 0;
        do{
            System.out.println("===BIBLIOTECA===");
            System.out.println("1. Agregar Libro");
            System.out.println("2. Eliminar Libro");
            System.out.println("3. Prestar Libro");
            System.out.println("4. Devolver Libro");
            System.out.println("5. Consultar Libros Disponibles");
            System.out.println("6. CONSULTAR LIBROS MAS PRESTADOS");
            System.out.println("7. Buscar Libro");
            System.out.println("0. Salir");
            opc = input.leerInt();
            switch (opc) {
                case 1:
                    System.out.println("1. Agregar Libro");
                    System.out.print("Cual es el ISBN del Libro?");
                    int codigoNuevo = input.leerInt();
                    Isbn IsbnNuevo = new Isbn(codigoNuevo);
                    System.out.print("Cual es el Apellido del Autor del Libro?");
                    String autorApellidoNuevo = input.leerString();
                    System.out.print("Cual es el Nombre del Autor del Libro?");
                    String autorNombreNuevo = input.leerString();
                    Autor autorNuevo = new Autor(autorApellidoNuevo, autorNombreNuevo);
                    System.out.print("Cual es el Titulo del Libro?");
                    String tituloNuevo = input.leerString();
                    System.out.print("Cual es la cantidad del Libro?");
                    int cantidadNueva = input.leerInt();
                    Libro nuevoLibro = new Libro(IsbnNuevo, autorNuevo, tituloNuevo, cantidadNueva);
                    agregarLibro(nuevoLibro);
                    
                    break;
                case 2:
                    System.out.println("2. Eliminar Libro");
                    System.out.print("Cual es el ISBN del Libro?");
                    int codigoAELiminar = input.leerInt();
                    for(int i =1; i< catalogo.size(); i++){
                        Libro eliminandoLibro = catalogo.get(i);
                        if(eliminandoLibro.getIsbn().getCodigo() == codigoAELiminar){
                            eliminarLibro(eliminandoLibro);
                        }
                    }
                    break;
                case 3:
                    System.out.println("===Prestar Libro===");
                    System.out.println("Como quieres buscar el libro?");
                    System.out.println("1. Autor-> Apellido/Nombre");
                    System.out.println("2. Isbn");
                    System.out.println("0. Salir");
                    int opc3 = 0;
                    switch (opc3) {
                        case 1:
                            System.out.print("Cual es el Apellido del Autor del Libro?");
                            String apellidoBuscar = input.leerString();
                            System.out.print("Cual es el Nombre del Autor del Libro?");
                            String nombreBuscar = input.leerString();
                            Autor autorBuscar = new Autor(apellidoBuscar, nombreBuscar);
                            Libro libroPorPrestar = buscarLibroPorAutor(autorBuscar);
                            if (libroPorPrestar != null){
                                prestarLibro(libroPorPrestar);
                            } else System.out.println("Error no hay libros para prestar *Autor*");
                            break;
                        case 2:
                            System.out.print("Cual es el ISBN del Libro?");
                            int codigoPrestar = input.leerInt();
                            Isbn isbnPrestar = new Isbn(codigoPrestar);
                            buscarLibroPorISBN(isbnPrestar);
                            Libro libroPorPrestarIsbn = buscarLibroPorISBN(isbnPrestar);
                            if (libroPorPrestarIsbn != null){
                                prestarLibro(libroPorPrestarIsbn);
                            } else System.out.println("Error no hay libros para prestar *ISBN*");
                            break;
                        case 3:
                            System.out.print("Volviendo...");
                            break;
                        default:
                            System.out.print("Error 404");
                            break;
                    }
                    break;

                case 4:
                    System.out.println("4. Devolver Libro");
                    System.out.print("Cual es el ISBN del Libro?");
                    int codigoDevolver = input.leerInt();
                    Isbn isbnDevolver = new Isbn(codigoDevolver);
                    Libro libroPorDevolver = buscarLibroPorISBN(isbnDevolver);
                    if (libroPorDevolver != null){
                        devolverLibro(libroPorDevolver);
                    } else System.out.println("Error no hay libros para devolver *ISBN*");
                    break;

                case 5:
                    System.out.println("5. Consultar Libros Disponibles");
                    System.out.print(librosDisponibles());
                    break;

                case 6:
                    System.out.println("6. CONSULTAR LIBROS MAS PRESTADOS");
                    prestamos.generarInforme();
                    break;

                case 7:
                    System.out.println("7. Buscar Libro");
                    System.out.println("Como quieres buscar el libro?");
                    System.out.println("1. Autor-> Apellido/Nombre");
                    System.out.println("2. Isbn");
                    System.out.println("0. Salir");
                    int opc7 = 0;
                    switch (opc7) {
                        case 1:
                            System.out.print("Cual es el Apellido del Autor del Libro?");
                            String apellidoBuscar = input.leerString();
                            System.out.print("Cual es el Nombre del Autor del Libro?");
                            String nombreBuscar = input.leerString();
                            Autor autorBuscar = new Autor(apellidoBuscar, nombreBuscar);
                            System.out.println(buscarLibroPorAutor(autorBuscar));

                            break;
                        case 2:
                            System.out.print("Cual es el ISBN del Libro?");
                            int codigoPrestar = input.leerInt();
                            Isbn isbnPrestar = new Isbn(codigoPrestar);
                            System.out.println(buscarLibroPorISBN(isbnPrestar));
                            break;
                        case 3:
                            System.out.print("Volviendo...");
                            break;
                        default:
                            System.out.print("Error 404");
                            break;
                    }
                    break;

                default:
                    break;
            }

        }while (opc !=0);
    }

    public static void agregarLibro(Libro libro){
        catalogo.add(libro);
    }
    public static void eliminarLibro(Libro libro){
        catalogo.remove(libro);
    }
    public static void prestarLibro(Libro libro){
        if(catalogo.contains(libro)){
            int i = catalogo.indexOf(libro);
            Libro libroPorPrestar = catalogo.get(i);
            if(libroPorPrestar.consultaEjemplares()){
                libroPorPrestar.setPrestado(1);
                catalogo.set(i, libroPorPrestar);
                prestamos.registrarPrestamo(libroPorPrestar);
            } else {
                System.out.print("No hay ejemplares disponibles.");
            }
        } else {
            System.out.print("Este libro no esta en el catalogo P");
        }
    }
    public static void devolverLibro(Libro libro){
        if(catalogo.contains(libro)){
            int i = catalogo.indexOf(libro);
            Libro libroPorDevolver = catalogo.get(i);
            libroPorDevolver.setDevolver(1);
            catalogo.set(i, libroPorDevolver);
        } else {
            System.out.print("Este libro no esta en el catalogo D");
        }
    }
    public static Libro buscarLibroPorAutor(Autor autor) {
        Libro libroEncontrado = null;
        for(int i =1; i< catalogo.size(); i++){
            Libro buscandoLibro = catalogo.get(i);
            if(buscandoLibro.getAutorApellido().equals(autor.getApellido())&&buscandoLibro.getAutorNombre().equals((autor.getNombre()))){
                libroEncontrado = buscandoLibro;
            }
        } return libroEncontrado;
    }
    public static Libro buscarLibroPorISBN(Isbn codigo){
        Libro libroEncontrado = null;
        for(int i =1; i< catalogo.size(); i++){
            Libro buscandoLibro = catalogo.get(i);
            if(buscandoLibro.getIsbn().getCodigo() == codigo.getCodigo()){
                libroEncontrado = buscandoLibro;
            }
        } return libroEncontrado;
    }
    public static String librosDisponibles(){
        String librosDisponibles = "";
        for(int i =1; i< catalogo.size(); i++){
            Libro libroDisponible = catalogo.get(i);
            if(libroDisponible.consultaEjemplares()){
                librosDisponibles += libroDisponible + "\n";
            }
        } return librosDisponibles;
    }



}
