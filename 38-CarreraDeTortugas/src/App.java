public class App {
    public static void main(String[] args) throws InterruptedException {
        Tortuga[] tortugas = new Tortuga[4];
        for(int i = 0; i < tortugas.length; i++){
            tortugas[i] = new Tortuga(i + 1);
        }
        System.out.println("Preparados, listos... YA!");
        for(Tortuga t : tortugas){
            t.start();
            System.out.println("Ha salido la tortuga" + t);
        }
        for(Tortuga t : tortugas){
            t.join();
        }
        System.out.println("Ha ganado la Tortuga-" + Tortuga.getPrimero());
    }
}
