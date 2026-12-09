import java.util.Random;

public class Productor extends Thread {
    private final Random random = new Random();
    private final Contenedor contenedor;

    public Productor(Contenedor contenedor) {
        this.contenedor = contenedor;
    }

    @Override 
    public void run(){
        try{
            int n = 0;
            while (true){
                Thread.sleep(0 + random.nextInt(2001));
                n++;
                contenedor.putElemento(n);
            }
        } catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }
    }
}


