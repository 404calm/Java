import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) throws InterruptedException {
        int numArchivos = 5;
        Path programa = Path.of("src", "CuentaPalabras.java");   // en Windows: src\CuentaPalabras.java
        File errores = new File("errores.txt");
        List<Process> procesos = new ArrayList<>();

        // 1. Lanzar un proceso por cada archivo
        for (int i = 1; i <= numArchivos; i++) {
            Path entrada = Path.of("Texto" + i + ".txt");
            Path salida = Path.of("Palabras_Texto" + i + ".txt");

            ProcessBuilder pb = new ProcessBuilder("java", programa.toString());
            pb.redirectInput(entrada.toFile());     // como el "<" de la terminal
            pb.redirectOutput(salida.toFile());     // lo que imprima va a este archivo
            pb.redirectError(ProcessBuilder.Redirect.appendTo(errores));

            try {
                procesos.add(pb.start());
                System.out.println("Lanzado: " + entrada);
            } catch (IOException e) {
                System.err.println(entrada + ": no se pudo lanzar (" + e.getMessage() + ")");
                procesos.add(null);
            }
        }

        // 2. Esperar a que terminen todos
        for (int i = 0; i < procesos.size(); i++) {
            Process p = procesos.get(i);
            if (p != null) {
                int codigo = p.waitFor();
                System.out.println("Texto" + (i + 1) + ".txt terminó con código " + codigo);
            }
        }
    }
}