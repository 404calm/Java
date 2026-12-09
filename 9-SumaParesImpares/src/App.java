/*18. Suma de pares e impares
Escribe un programa que recorra un array de enteros y 
calcule la suma de los números pares y la suma de los impares por separado.*/
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Cuantos numeros quieres sumar numeros a sumar:");
        Scanner sc = new Scanner(System.in);

        int cantidad = sc.nextInt();



        int vector [] = new int[cantidad];// = { 1, 5, 4, 3 , 8};

        for (int i=0; i < cantidad; i++){
            System.out.print("Dame el numero " + (i + 1)  + ":");
            vector [i] = sc.nextInt();
        }

        int sumaPar = 0;
        int sumarImpar = 0;

        //FOR TRADICIONAL
        /*for (int i= 0; i< vector.length; i++) {
            if (vector [i] % 2 == 0) {
                sumaPar += vector[i];
            }
            else {
                sumarImpar += vector[i];
            }
        }*/
        //FOR MEJORADO
        for (int valor:vector) {
            if (valor % 2 == 0) {
                sumaPar += valor;
            }
            else {
                sumarImpar += valor;
            }
        }
        System.out.println("la suma de los numeros pares es: " + sumaPar);
        System.out.println("la suma de los numeros impares es: " + sumarImpar);
        sc.close();
    }
}
