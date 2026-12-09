public class Puente {
    private static final int PESO_MAX = 200;
    private int totalPersonas = 0;
    private static final int PERSONAS_MAX = 3;
    private int totalPeso = 0;
    private int totalPersonasEsperando = 0;


    public synchronized void entrar(int idPersona, int peso) throws InterruptedException{
        System.out.println("Ha llegado la persona" + idPersona);
        totalPersonasEsperando += 1;
        while((totalPersonas == PERSONAS_MAX) || ((totalPeso + peso) > PESO_MAX)){
            System.out.println("La persona" + idPersona + " espera.");
            System.out.println("Personas esperando: " + totalPersonasEsperando);
            wait();
        } 
        totalPersonasEsperando -= 1;
        totalPeso += peso;
        totalPersonas += 1;
        System.out.println("La persona " + idPersona + "ha empezado a cruzar el puente.");
        System.out.println("Personas en el Puente: " + totalPersonas);
        System.out.println("Peso total en el puente: " + totalPeso);
        notifyAll();
    }

    public synchronized void salir(int idPersona, int peso) throws InterruptedException{
        while(totalPersonas == 0){
            wait();
        }
        totalPeso -= peso;
        totalPersonas -= 1;
        System.out.println("La persona " + idPersona + "ha salido del puente.");
        notifyAll();
    }
    
}
