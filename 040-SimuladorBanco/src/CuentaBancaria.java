public class CuentaBancaria {
    private double saldo;
    private String nombreBanco;

    public CuentaBancaria(double saldo, String nombreBanco) {
        this.saldo = saldo;
        this.nombreBanco = nombreBanco;
    }

    public void depositar(int idCliente, double cantidad) {
        System.out.println("Cliente " + idCliente + " intenta depositar: $" + cantidad);
        double saldoAnterior = saldo;
        saldo = saldo + cantidad;
        System.out.println("Cliente " + idCliente + " depositó: $" + cantidad);
        System.out.println("Saldo anterior: $" + saldoAnterior + ", Nuevo saldo: $" + saldo);
    }

    public void retirar(int idCliente, double cantidad) {
        System.out.println("Cliente " + idCliente + " intenta retirar: $" + cantidad);
        double saldoAnterior = saldo;
        saldo = saldo - cantidad;
        System.out.println("Cliente " + idCliente + " retiró: $" + cantidad);
        System.out.println("Saldo anterior: $" + saldoAnterior + ", Nuevo saldo: $" + saldo);
    }

    public double getSaldo() {
        return saldo;
    }

    public String getNombreBanco() {
        return nombreBanco;
    }
}