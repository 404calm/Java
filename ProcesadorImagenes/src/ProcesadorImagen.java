import java.util.Random;

public class ProcesadorImagen {
    private static final Random random = new Random();

    public static String procesar(int opc) {
        int aleatorio = random.nextInt(100);
        if(aleatorio <90){
            return "Exito";
        }else{
            return "error";
        }
    }

    public static void main(String[] args) {
        int opc = Integer.parseInt(args[0]);

        System.out.println(procesar(opc));
    }
}
