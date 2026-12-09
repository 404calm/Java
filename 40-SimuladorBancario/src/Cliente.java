import java.util.Random;

public class Cliente extends Thread {
    private final int idCliente;
    private final CuentaBancaria cuenta;
    private final static double CANTIDAD = 100.00;
    private final static Random random = new Random();

    public Cliente(int idCliente, CuentaBancaria cuenta){
        super("CLIENTE - " + idCliente);
        this.idCliente = idCliente;
        this.cuenta = cuenta;
    }

    @Override 
    public void run(){

        try{
            for(int i = 0; i < 3; i++){
                Thread.sleep(random.nextInt(1001));
                if(random.nextBoolean()){
                    cuenta.depositar(idCliente, CANTIDAD);
                } else {
                    cuenta.retirar(idCliente, CANTIDAD);
                }
            }
        } catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }

    }


    
    
}
