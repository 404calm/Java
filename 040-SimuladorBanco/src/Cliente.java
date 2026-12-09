public class Cliente extends Thread {
    private CuentaBancaria cuenta;
    private int idCliente;

    public Cliente(CuentaBancaria cuenta, int idCliente) {
        this.cuenta = cuenta;
        this.idCliente = idCliente;
    }

    public void run() {
        for (int i = 0; i < 3; i++) {
            int opcion = (int) (Math.random() * 2);
            if (opcion == 0) {
                cuenta.depositar(idCliente, 100);
            } else {
                cuenta.retirar(idCliente, 100);
            }
            try {
                Thread.sleep((int) (Math.random() * 1000));
            } catch (InterruptedException e) {
                System.out.println("Error en el cliente " + idCliente);
            }
        }
    }
}