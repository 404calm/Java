public class Cuenta {
    // atributo
    private int numeroCuenta;
    private String nombre;
    private double saldo;

    // Constructor
    public Cuenta(int numeroCuenta, String nombre, double saldo) {
        this.numeroCuenta = numeroCuenta;
        this.nombre = nombre;
        this.saldo = saldo;
    }

    // getter
    public int getNumeroCuenta(){
        return numeroCuenta;
    }
    public String getNombre() {
        return nombre;
    }
    public double getSaldo() {
        return saldo;
    }
    // setter
    public void  setNumeroCuenta(int numeroCuenta){
        this.numeroCuenta = numeroCuenta;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public void setSaldo(double saldo) throws ValorInvalidoExcepcion{
        if(saldo > 0){
            this.saldo = saldo;
        } else {
            throw new ValorInvalidoExcepcion("El saldo no puede ser negativo.");
        }
    }
    //metodos propios
    public void depositar(double cantidad) throws ValorInvalidoExcepcion{
        if(cantidad <= 0 ){
            throw new ValorInvalidoExcepcion("La cantidad a depositar no puede ser negativa o nula.");
        } else {
            saldo += cantidad; 
        }
    }
    public void retirar(double cantidad) throws ValorInvalidoExcepcion{
        if(cantidad > saldo || cantidad <= 0){
            throw new ValorInvalidoExcepcion("La cantidad a retirar no puede ser negativa o nula.");
        } else {
            saldo -= cantidad;
        }
    }
}
