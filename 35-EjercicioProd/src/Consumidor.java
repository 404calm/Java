public class Consumidor extends Thread {

    private Contenedor contenedor;

    public Consumidor(Contenedor contenedor) {
        this.contenedor = contenedor;
    }

    public void run() {
        while (true) {
            int numero = contenedor.sacar();
            System.out.println("Consumidor ha sacado: " + numero);
            try {
                Thread.sleep(800);
            } catch (InterruptedException e) {
                System.out.println("Error en el consumidor");
            }
        }
    }
}