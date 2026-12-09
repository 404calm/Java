public class Contenedor {
    private static final int CAPACIDAD_MAX = 5;
    private int[] stock = new int[CAPACIDAD_MAX];
    private int contador = 0;

    public synchronized void putElemento(int elemento) throws InterruptedException{
        while(contador == CAPACIDAD_MAX){
            wait();
        }
        stock[contador] = elemento;
        contador ++;
        System.out.println("P -> Se deposita la pieza numero: " + elemento);
        notifyAll();
    }

    public synchronized int getElemento() throws InterruptedException{
        while(contador == 0){
            wait();
        }
        contador--;
        int piezaId = stock[contador];
        System.out.println("C -> Se consume la pieza numero: " + piezaId);
        notifyAll();
        return piezaId;
    }

    public synchronized boolean verificarDisponible(){
        return contador > 0;
    }

}
