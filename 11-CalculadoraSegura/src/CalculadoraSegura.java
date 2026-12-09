import java.util.InputMismatchException;
import java.util.Scanner;

public class CalculadoraSegura {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int opc = 9, a = 0, b = 0;

        do {
            menu();
            try {
                opc = Integer.parseInt(sc.nextLine());
                if (opc !=0){
                    System.out.println("Dame el primer numero:");
                    a = Integer.parseInt(sc.nextLine());
                    System.out.println("Dame el segundo numero:");
                    b = Integer.parseInt(sc.nextLine());
                }

                switch (opc) {
                    case 1: System.out.println("El resultado es:" + (a+b));
                        break;
                    case 2: System.out.println("El resultado es:" + (a-b));
                        break;
                    case 3: System.out.println("El resultado es:" + (a*b));
                        break;
                    case 4: System.out.println("El resultado es:" + (a/b));
                        break;
                }
            }
        

            catch (ArithmeticException e) {
                System.out.println("No se puede dividir por 0");
            }
            catch (NumberFormatException e) {
                System.out.println("No se admiten caracteres");
            }

        } while (opc != 0);
        sc.close();
    }

    public static void menu() {
        System.out.println("\n1.SUMAR");
        System.out.println("2.RESTAR");
        System.out.println("3.MULTIPLICAR");
        System.out.println("4.DIVIDIR");
    }
}
