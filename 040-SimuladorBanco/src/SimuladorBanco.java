public class SimuladorBanco {
    public static void main(String[] args) {
        CuentaBancaria cuenta = new CuentaBancaria(500, "Banco Santander");

        Cliente[] clientes = new Cliente[5];
        for (int i = 0; i < 5; i++) {
            clientes[i] = new Cliente(cuenta, i + 1);
        }

        for (int i = 0; i < 5; i++) {
            clientes[i].start();
        }

        System.out.println("Simulación completada Saldo final: $" + cuenta.getSaldo());
    }
}