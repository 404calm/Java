public class Contenedor {

    private int elemento;
    private boolean lleno = false;

    public synchronized void poner(int valor) {
        while (lleno) {
            try {
                wait();
            } catch (InterruptedException e) {
                System.out.println("Error en poner");
            }
        }
        elemento = valor;
        lleno = true;
        notifyAll();
    }

    public synchronized int sacar() {
        while (!lleno) {
            try {
                wait();
            } catch (InterruptedException e) {
                System.out.println("Error en sacar");
            }
        }
        int valor = elemento;
        lleno = false;
        notifyAll();
        return valor;
    }

    public synchronized boolean hayElemento() {
        return lleno;
    }
}
