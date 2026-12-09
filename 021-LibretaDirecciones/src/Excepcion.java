public class Excepcion extends Exception{
    public Excepcion (String mensaje){
        System.out.print("Se produjo un error " + mensaje);
    }
}
