import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class App {
    public static void main(String[] args) throws IOException, InterruptedException {
        String[] archivos = {"Calculadora/src/Operaciones1.txt", "Calculadora/src/Operaciones2.txt", "Calculadora/src/Operaciones3.txt", "src/Operaciones4.txt", "src/Operaciones5.txt"};
        int maxLineas = 3;
        
        for(String archivo : archivos){
            System.out.println("===" + archivo + "===");
            try(BufferedReader br = new BufferedReader(new FileReader(archivo))){
                String linea;
                int leidas = 0;
                while (leidas < maxLineas && (linea = br.readLine()) !=null){
                    leidas ++;
                    String[] partes = linea.split(",");

                    if(partes.length !=3){
                        System.err.println("Linea mal formada: " + linea);
                    }
                    String op = partes[0].trim();
                    double num1 = Double.parseDouble(partes[1].trim());
                    double num2 = Double.parseDouble(partes[2]);

                    Process p = lanzarCalculadora(op, num1, num2);
                    int codigo = p.waitFor();
                    System.out.println("codigo: " + codigo);
                }
            }
        }
        
        Process p = lanzarCalculadora("/", 5, 6);
        int codigo = p.waitFor();
        System.out.println("codigo: " + codigo);
    }
    public static Process lanzarCalculadora(String op, double num1, double num2) throws IOException{
        ProcessBuilder pb = new ProcessBuilder(
            "java", "-cp", "bin", "Calculadora", op, String.valueOf(num1), String.valueOf(num2));
        pb.directory(new File(System.getProperty("user.dir")));
        pb.inheritIO();
        return pb.start();
    }
}
