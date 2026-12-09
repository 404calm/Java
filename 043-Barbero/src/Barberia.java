import java.util.Random;

public class Barberia {
    private final int SILLAS_DE_CORTE_MAX;
    private final int ASIENTOS_DE_ESPERA_MAX;
    private final int TIEMPO_CORTE_MIN;
    private final int TIEMPO_CORTE_MAX;
    private int esperando = 0;
    private int sentado = 0;
    private int clientesPerdidos = 0;
    private static final Random random = new Random();

    public Barberia (int SILLAS_DE_CORTE_MAX, int ASIENTOS_DE_ESPERA_MAX, int TIEMPO_CORTE_MIN, int TIEMPO_CORTE_MAX){
        this.SILLAS_DE_CORTE_MAX = SILLAS_DE_CORTE_MAX;
        this.ASIENTOS_DE_ESPERA_MAX = ASIENTOS_DE_ESPERA_MAX;
        this.TIEMPO_CORTE_MIN = TIEMPO_CORTE_MIN;
        this.TIEMPO_CORTE_MAX = TIEMPO_CORTE_MAX;
    }

    public int getEsperando(){
        return esperando;
    }
    public int getSentado(){
        return sentado;
    }
    public int getClientePerdidos(){
        return clientesPerdidos;
    }

    public synchronized void entradaCliente(int idCliente) throws InterruptedException{
        if(esperando < ASIENTOS_DE_ESPERA_MAX){
            System.out.println("Cliente espera" + idCliente);
            esperando += 1;
            sentarse(idCliente);
        } else {
            clientesPerdidos += 1;
            System.out.println("Cliente perdido" + idCliente);
        }
        notifyAll();
    }

    public synchronized void sentarse(int idCliente) throws InterruptedException{
        while(sentado == SILLAS_DE_CORTE_MAX){
            wait();
        }
        System.out.println("Cliente se sienta" + idCliente);
        esperando -= 1;
        sentado += 1;
        notifyAll();
    }

    public synchronized void cortarPelo() throws InterruptedException{
        while (sentado == 0) {
            wait();
            System.out.println("Barbero dormido");
        }
        Thread.sleep(TIEMPO_CORTE_MIN + random.nextInt(TIEMPO_CORTE_MAX));
        System.out.println("Cliente se corta el pelo");
        sentado -= 1;
        notifyAll();
    }
    
}
