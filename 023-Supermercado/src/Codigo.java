public class Codigo {
    private int codigo;
    private static int nextCodigo = 100;

    public Codigo (){
        nextCodigo +=1;
        this.codigo = nextCodigo;
    }

    public int getCodigo(){
        return codigo;
    }
}
