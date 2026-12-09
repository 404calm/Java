public class Productor extends Thread {

    private Contenedor contenedor;
    private int numero = 0;

    public Productor(Contenedor contenedor) {
        this.contenedor = contenedor;
    }

    public void run() {
        while (true) {
            contenedor.poner(numero);
            System.out.println("Productor ha puesto: " + numero);
            numero++;
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("Error en el productor");
            }
        }
    }
}
