import java.util.Random;

public class App {
    private static final Random random = new Random();
    public static void main(String[] args) throws Exception {
        Puente puente = new Puente();
        int i = 0;
        while (true){
            i ++;
            Thread.sleep(1000 + random.nextInt(29001));
            Persona pers = new Persona(i, puente);
            pers.run();
        }
    }
}
