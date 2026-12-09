import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class CuentaPalabras {

    public static void main(String[] args) throws IOException{
        int total = 0;
        try(BufferedReader br = new BufferedReader(new InputStreamReader(System.in))){
            String linea;
            while ((linea = br.readLine()) !=null){
                total += contarPalabras(linea);
            }
        }
        System.out.println("Total: " + total + " palabras.");

    }

    public static int contarPalabras(String texto){
        texto = texto.trim();
        if (texto.isEmpty()){
            return 0; 
        } else{
            return texto.split("\\s+").length;
        }
    }
    
}
