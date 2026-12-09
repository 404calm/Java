public class SimuladorDeBanco {
    public static void main(String[] args) throws Exception {
        System.out.println("=====BANCARLOS=====");
        CuentaBancaria c = new CuentaBancaria("BANCARLOS", 500);
        Cliente[] clientes = new Cliente[4];
        for(int i = 0; i < clientes.length; i++){
            clientes[i] = new Cliente(i+1, c);
        }
        for(Cliente p : clientes){
            p.start();
        }
        for(Cliente p : clientes){
            p.join();
        }
        System.out.println("FIN");
    }
}
