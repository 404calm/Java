import java.util.Random;

public class Tortuga extends Thread {
    private static int primero = 0;
    private final int id;
    private final Random random = new Random();

    public Tortuga(int id){
        super("Tortuga-" + id);
        this.id = id;
    }

    private static synchronized void cruzarMeta(int id, String nombre){
        System.out.println(nombre + " ha cruzado la meta.");
        if (primero == 0){
            primero = id;
        }
    }

    public static synchronized int getPrimero(){
        return primero;
    }

    @Override 
    public void run(){
        try{
            for(int i = 1; i <= 10; i++){
                Thread.sleep(50 + random.nextInt(251));
            }
            cruzarMeta(id, getName());
        } catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }
    }
    
}
