public class Cliente extends Thread{
    private final Barberia barberia;
    private final int idCliente;

    public Cliente(int idCliente, Barberia barberia){
        this.idCliente = idCliente;
        this.barberia = barberia;
    }
    public int getIdCliente(){
        return idCliente;
    }
    @Override
    public void run(){
        try{
            barberia.entradaCliente(idCliente);

        }catch (InterruptedException e){

        }

    }
}

