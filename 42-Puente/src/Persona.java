import java.util.Random;

public class Persona implements Runnable  {
    private final int idPersona;
    private final Puente puente;
    private int peso = 40;
    private final static Random random = new Random();

    public Persona(int idPersona, Puente puente) {
        this.idPersona = idPersona;
        this.peso = 40;
        this.puente = puente;
    }

    public int getPeso(){
        return peso;
    }
    public int getIdPersona(){
        return idPersona;
    }

    @Override
    public void run() {
        try {
            peso += random.nextInt(81);
            puente.entrar(idPersona, peso);
            Thread.sleep(10000 + random.nextInt(40001));
            puente.salir(idPersona, peso);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

    }
}
