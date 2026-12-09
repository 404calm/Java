//un numero perfecto es aquel que es igual a la suma
//de sus divisores propios (excluyendo el mismo numero)
//ej 6 = 1+2+3

//calcular los divisroes del numero
//divide el numero por todos los numeros desde 1
//hasta el numero -1
//Comprueba si el resto es cero para sumarlo
//comprobar si es suma es igual al numero 
import java.util.Scanner;

public class NumeroPerfecto {
    public static void main(String[] args) {
        int numero, suma;
        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduce un numero: ");
        numero = teclado.nextInt();
        suma = 0;
        for (int i= 1; i < numero; i++)
            if (numero % i == 0){
                suma += i;
            }
        if (numero > 0 && suma == numero) {
            System.out.print("El numero " + numero + " es perfecto.");
        } else {
            System.out.print("El numero " + numero + " no es perfecto.");
        }
        teclado.close();
    }
}
