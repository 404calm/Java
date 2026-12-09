public class App {
    public static void main(String[] args) throws Exception {
        Contenedor c = new Contenedor();
        Productor p = new Productor(c);
        Consumidor k = new Consumidor(c);
        p.start();
        k.start();
    }
}
