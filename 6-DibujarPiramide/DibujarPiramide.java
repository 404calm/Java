import java.util.Scanner;

public class DibujarPiramide {
    public static void main(String[] args) {
        int alto, linea, columna, espaciosIzq, asteriscos;

        Scanner sc = new Scanner(System.in);

        System.out.print("Dime como de alta quieres que sea la piramide: ");
        alto = sc.nextInt();

        if (alto > 0) {
            espaciosIzq = alto - 1;   // la punta empieza lo más a la derecha
            asteriscos = 1;           // la punta es un solo asterisco

            for (linea = 1; linea <= alto; linea++) {
                // Espacios de la izquierda
                for (columna = 1; columna <= espaciosIzq; columna++) {
                    System.out.print(" ");
                }
                // Asteriscos de la línea
                for (columna = 1; columna <= asteriscos; columna++) {
                    System.out.print("*");
                }
                System.out.println();

                espaciosIzq--;      // cada línea, un espacio menos
                asteriscos += 2;    // y dos asteriscos más
            }
        } else {
            System.out.println("El alto tiene que ser mayor que 0.");
        }

        sc.close();
    }
}