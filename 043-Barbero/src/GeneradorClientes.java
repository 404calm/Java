public class GeneradorClientes extends Thread{
    private Cliente cliente;
    private int idCliente = 0;
    private final Barberia barberia;

    public GeneradorClientes(Barberia barberia){
        this.barberia = barberia;
    }

    @Override 
    public void run(){
        try{
            while (true) {
                idCliente += 1;
                Cliente cliente = new Cliente(idCliente, barberia);
                System.out.println(idCliente);
                cliente.start();
                Thread.sleep(1000);
            }
        } catch (InterruptedException e){
        }
    }
}
