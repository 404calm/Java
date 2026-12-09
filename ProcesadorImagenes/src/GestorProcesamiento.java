import java.io.*;

public class GestorProcesamiento {
    public void lanzarProcesamiento(Integer n1) {
        String clase = System.getProperty("user.dir") + "\\src\\ProcesadorImagen.java";
        ProcessBuilder pb;
        try {
                pb = new ProcessBuilder("java", clase, n1.toString());
                pb.inheritIO();
                pb.start();
        } catch (Exception e) {
                e.printStackTrace();
        }
}

public static void main(String[] args) {
        final int NUM_PROC = 1;
        ProcesadorImagen l = new ProcesadorImagen();
        String nombreArchivo;
        int n1;

        for(int i = 1; i <= NUM_PROC; i++) {
            nombreArchivo = "operacion_" + i + ".txt";
            try (BufferedReader reader = new BufferedReader(new FileReader(new File(nombreArchivo)))) {
                n1 = Integer.parseInt(reader.readLine());
                l.procesar(n1);
                System.out.println("Lanzado proceso " + i);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        System.out.println("Ok");
}    
}

