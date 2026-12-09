
import java.util.Scanner;

public class App {
    static Scanner sc = new Scanner(System.in);
    static GestorDeArchivo archivo = new GestorDeArchivo();

    public static void main(String[] args) throws Exception {
        LibretaDeDirecciones nuevaLibretaDeDirecciones = new LibretaDeDirecciones();
        int opc = -1;
        do {
            System.out.println("\n=====MENU===== ");
            System.out.println("1. Añadir Contacto ");
            System.out.println("2. Buscar Contacto");
            System.out.println("3. Listar Contactos");
            System.out.println("4. Eliminar Contacto");
            System.out.println("5. Cargar Libreta de Direcciones");
            System.out.println("6. Guardar Libreta de Direcciones");
            System.out.println("0. SALIR");
            opc = sc.nextInt();
            sc.nextLine();
            switch (opc) {

                case 1:
                    System.out.print("\033[H\033[2J");
                    System.out.println("Cual es el nombre del contacto: ");
                    String nuevoContactoNombre = sc.nextLine();
                    System.out.println("Cual es el telefono del contacto: ");
                    String nuevoContactoTelefono = sc.nextLine();
                    sc.nextLine();
                    Contacto nuevoContacto = new Contacto(nuevoContactoNombre, nuevoContactoTelefono);
                    nuevaLibretaDeDirecciones.setContacto(nuevoContacto);
                    System.out.println(nuevoContacto);
                    break;

                case 2:
                    System.out.print("\033[H\033[2J");
                    System.out.println("1. Buscar por nombre");
                    System.out.println("2. Buscar por telefono");
                    opc = sc.nextInt();
                    sc.nextLine();
                    switch (opc) {
                        case 1:
                            System.out.print("\033[H\033[2J");
                            System.out.println("Cual es el nombre del contacto: ");
                            String buscarContactoNombre = sc.nextLine();
                            System.out.println(nuevaLibretaDeDirecciones.getContactoNombre(buscarContactoNombre));
                            break;

                        case 2:
                            System.out.print("\033[H\033[2J");
                            System.out.println("Cual es el telefono del contacto: ");
                            String buscarContactoTelefono = sc.nextLine();
                            System.out.println(nuevaLibretaDeDirecciones.getContactoTelefono(buscarContactoTelefono));                        
                            break;
                    
                        default: 
                            System.out.print("\033[H\033[2J");
                            System.out.print("Error de busqueda");
                            break;
                    }
                    break;
                case 3:
                    System.out.print("\033[H\033[2J");
                    System.out.println(nuevaLibretaDeDirecciones);
                    break;
                case 4:
                    System.out.print("\033[H\033[2J");
                    System.out.println("1. Buscar por nombre");
                    System.out.println("2. Buscar por telefono");
                    opc = sc.nextInt();
                    sc.nextLine();
                    switch (opc) {
                        case 1:
                            System.out.print("\033[H\033[2J");
                            System.out.println("Cual es el nombre del contacto: ");
                            String eliminarContactoNombre = sc.nextLine();
                            System.out.println("Se ha eliminado el contacto" + nuevaLibretaDeDirecciones.getContactoNombre(eliminarContactoNombre));
                            nuevaLibretaDeDirecciones.eliminarContactoNombre(eliminarContactoNombre);
                            break;

                        case 2:
                            System.out.print("\033[H\033[2J");
                            System.out.println("Cual es el telefono del contacto: ");
                            String eliminarContactoTelefono = sc.nextLine();
                            System.out.println("Se ha eliminado el contacto: " + nuevaLibretaDeDirecciones.getContactoTelefono(eliminarContactoTelefono));
                            nuevaLibretaDeDirecciones.eliminarContactoTelefono(eliminarContactoTelefono);                                                                             
                            break;
                    
                        default: 
                            System.out.print("\033[H\033[2J");
                            System.out.print("Error de eliminar");
                            break;
                    }
                    break;
                case 5:
                    System.out.print("\033[H\033[2J");
                    System.out.print("5. CARGAR ARCHIVO");
                    nuevaLibretaDeDirecciones.setLista(archivo.leerLibreta());
                    

                    break;
                case 6:
                    System.out.print("\033[H\033[2J");
                    System.out.print("6. GUARDAR ARCHIVO");
                    archivo.escribirLibreta(nuevaLibretaDeDirecciones.getLista());
                    

                    break;
                case 0:
                    System.out.print("\033[H\033[2J");
                    System.out.println("HASTA LA PROXIMA");
                    break;
                default:
                    System.out.print("\033[H\033[2J");
                    System.out.println("ERROR MENU");
                    break;
                
            }
        } while (opc != 0);
        sc.close();
    }
}
