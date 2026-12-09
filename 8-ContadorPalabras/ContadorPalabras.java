import java.util.Scanner;

public class ContadorPalabras {

    public static void main(String[] args) {
        String texto;
        int palabras;

        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce un texto para contar las palabras: ");
        texto = sc.nextLine();

        String frase = texto.trim();

        if (frase.isEmpty()){
            palabras = 0;
        } else{
            palabras = frase.split("\\s+").length;
        }
        System.out.println("Palabras: " + palabras);
        
        sc.close();
    }
    
}
