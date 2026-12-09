public class Sala {

    private final int numero;
    private final int capacidad;
    private int ocupacion;

    public Sala(int numero, int capacidad) {
        this.numero = numero;
        this.capacidad = capacidad;
        this.ocupacion = 0;
    }

    public int getNumero() {
        return numero;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public synchronized int getOcupacion() {
        return ocupacion;
    }

    public synchronized void entrar(String estudiante) throws InterruptedException {
        System.out.println(estudiante + " intenta entrar en la sala " + numero
                + " (" + ocupacion + "/" + capacidad + ")");
        while (ocupacion == capacidad) {
            System.out.println(estudiante + " espera: la sala " + numero + " está llena");
            wait();
        }
        ocupacion++;
        System.out.println(estudiante + " ENTRA en la sala " + numero
                + " (" + ocupacion + "/" + capacidad + ")");
    }

    public synchronized void salir(String estudiante) {
        ocupacion--;
        System.out.println(estudiante + " SALE de la sala " + numero
                + " (" + ocupacion + "/" + capacidad + ")");
        notifyAll();
    }
}