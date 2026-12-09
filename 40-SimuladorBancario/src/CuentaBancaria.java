public class CuentaBancaria {
    private double saldo;
    private String nombre;

    public CuentaBancaria(String nombre, double saldo) {
        this.saldo = saldo;
        this.nombre = nombre;
    }

    public synchronized double getSaldo() {
        return saldo;
    }

    public synchronized void depositar(int idCliente, double cantidad) {
        System.out.println("-----");
        System.out.println("CLIENTE: " + idCliente + " intenta depositar: " + cantidad);
        double saldoAnterior = getSaldo();
        if (cantidad >= 0) {
            saldo += cantidad;
            System.out.println("CLIENTE: " + idCliente + " HA DEPOSITADO " + cantidad);
        } else {
            System.out.println("CLIENTE: " + idCliente + " NO HA PODIDO DEPOSITAR UNA CANTIDAD NEGATIVA.");
        }
        System.out.println("SALDO ANTERIOR: " + saldoAnterior + " || SALDO ACTUAL: " + getSaldo());

    }

    public synchronized void retirar(int idCliente, double cantidad) {
        System.out.println("-----");
        System.out.println("CLIENTE: " + idCliente + " intenta retirar " + cantidad);
        double saldoAnterior = getSaldo();
        if (cantidad >= 0) {
            if (cantidad <= saldo) {
                saldo -= cantidad;
                System.out.println("CLIENTE: " + idCliente + " HA RETIRADO " + cantidad);
            } else {
                System.out.println("CLIENTE: " + idCliente + " NO HAY SALDO SUFICIENTE PARA RETIRAR " + cantidad);
            }
        } else {
            System.out.println("CLIENTE: " + idCliente + " NO HA PODIDO RETIRAR UNA CANTIDAD NEGATIVA.");
        }
        System.out.println("SALDO ANTERIOR: " + saldoAnterior + " || SALDO ACTUAL: " + getSaldo());
    }

}
