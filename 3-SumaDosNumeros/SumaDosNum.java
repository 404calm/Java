import java.util.Scanner;

public class SumaDosNum {
    
    public static void main(String[] args) {
        int numero1, numero2, resultado;
        Scanner teclado = new Scanner(System.in);

        System.out.print("introduce el numero 1: ");
        numero1 = teclado.nextInt();
        System.out.print("Introduce el numero 2: ");
        numero2 = teclado.nextInt();

        resultado = numero1 + numero2;

        System.out.println("La suma es " +resultado);
        teclado.close();
        
    }
}