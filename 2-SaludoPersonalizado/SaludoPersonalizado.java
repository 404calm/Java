import java.util.Scanner;

public class SaludoPersonalizado {

    public static void main(String[] args) {
        // 1. Crear un objeto Scanner para leer la entrada del teclado
        Scanner teclado = new Scanner(System.in);

        // 2. Pedir al usuario que introduzca su nombre
        System.out.print("Por favor, introduce tu nombre: ");

        // 3. Leer el nombre introducido y almacenarlo en una variable
        String nombre = teclado.nextLine();

        // 4. Mostrar el saludo personalizado
        System.out.println("¡Hola, buenos días, " + nombre + "!");

        // 5. Cerrar el Scanner (opcional pero buena práctica)
        teclado.close();
    }
}