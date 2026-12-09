public class Main {
    public static void main(String[] args) throws Exception {
        Barberia barberia = new Barberia(1, 3, 1000, 2000);
        Barbero barbero = new Barbero(barberia);
        GeneradorClientes generador = new GeneradorClientes(barberia);
        barbero.start();
        generador.start();
    }
}
