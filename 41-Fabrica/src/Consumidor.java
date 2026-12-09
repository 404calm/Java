import java.util.Random;

public class Consumidor extends Thread{
    private final Random random = new Random();
    private final Contenedor contenedor;

    public Consumidor(Contenedor contenedor){
        this.contenedor = contenedor;
    }

    @Override 
    public void run(){
        try{
            while (true){
                Thread.sleep(3000 + random.nextInt(2001));
                contenedor.getElemento();
            }
        } catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }
    }
}

