import java.util.Scanner;
import java.util.StringTokenizer;
public class Acronimos {
    public static void main(String[] args) {
        String frase, nuevaFrase, acronimos;
        Scanner sc = new Scanner(System.in);
    
        System.out.println("Dame una frase para generar los acronimos:");
        frase = sc.nextLine().toUpperCase();
        nuevaFrase = frase.replaceAll("\\bDE|LA|EL\\b", "");
        StringTokenizer acronimos = new StringTokenizer(nuevaFrase, " ");
        System.out.println("El acronimo de" + frase + "es:");
        do {

        } while (acronimos.hasMoreTokens());


    }
}
/*Implementa un programa que:

Tome la primera letra de cada palabra
Ignore palabras como "de", "la", "el"
Maneje correctamente las siglas ya existentes
Ejemplo: "Documento Nacional de Identidad DNI" → "DNI" */