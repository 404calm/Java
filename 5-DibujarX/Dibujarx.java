import java.util.Scanner;

public class Dibujarx {
    public static void main(String[] args) {
        int alto, linea, columna, espaciosIzq, espaciosCentro, mitad;

        Scanner sc = new Scanner(System.in);

        System.out.print("Dime como de alta quieres que sea la X: ");
        alto = sc.nextInt();

        mitad = alto / 2;
        espaciosCentro = 0;
        espaciosIzq = 0;

        if (alto > 0 && alto % 2 == 0) {
            // ===== ALTO PAR =====

            // Mitad de arriba: la X se va cerrando
            espaciosIzq = 0;
            espaciosCentro = alto - 2;
            for (linea = 1; linea <= mitad; linea++) {
                for (columna = 1; columna <= espaciosIzq; columna++) {
                    System.out.print(" ");
                }
                System.out.print("*");
                for (columna = 1; columna <= espaciosCentro; columna++) {
                    System.out.print(" ");
                }
                System.out.println("*");
                espaciosIzq++;
                espaciosCentro -= 2;
            }

            // Mitad de abajo: la X se va abriendo
            espaciosIzq = mitad - 1;
            espaciosCentro = 0;
            for (linea = 1; linea <= mitad; linea++) {
                for (columna = 1; columna <= espaciosIzq; columna++) {
                    System.out.print(" ");
                }
                System.out.print("*");
                for (columna = 1; columna <= espaciosCentro; columna++) {
                    System.out.print(" ");
                }
                System.out.println("*");
                espaciosIzq--;
                espaciosCentro += 2;
            }

        } else if (alto > 0 && alto % 2 != 0) {
            // ===== ALTO IMPAR =====

            // Mitad de arriba
            espaciosIzq = 0;
            espaciosCentro = alto - 2;
            for (linea = 1; linea <= mitad; linea++) {
                for (columna = 1; columna <= espaciosIzq; columna++) {
                    System.out.print(" ");
                }
                System.out.print("*");
                for (columna = 1; columna <= espaciosCentro; columna++) {
                    System.out.print(" ");
                }
                System.out.println("*");
                espaciosIzq++;
                espaciosCentro -= 2;
            }

            // Línea central: un solo asterisco
            for (columna = 1; columna <= mitad; columna++) {
                System.out.print(" ");
            }
            System.out.println("*");

            // Mitad de abajo
            espaciosIzq = mitad - 1;
            espaciosCentro = 1;
            for (linea = 1; linea <= mitad; linea++) {
                for (columna = 1; columna <= espaciosIzq; columna++) {
                    System.out.print(" ");
                }
                System.out.print("*");
                for (columna = 1; columna <= espaciosCentro; columna++) {
                    System.out.print(" ");
                }
                System.out.println("*");
                espaciosIzq--;
                espaciosCentro += 2;
            }

        } else {
            System.out.println("El alto tiene que ser mayor que 0.");
        }

        sc.close();
    }
}