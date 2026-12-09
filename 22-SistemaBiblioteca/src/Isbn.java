public class Isbn {
    private int codigo;
    private static int nextCodigo = 100;

    public Isbn(int codigo){
        nextCodigo +=1;
        this.codigo = nextCodigo;
    }
    //GETTERS
    public int getCodigo(){
        return codigo;
    }
    @Override 
    public String toString(){
        return "Codigo: " + codigo;
    }
}
