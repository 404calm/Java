package eccomerce;

import java.util.Scanner;

public class Teclado {
    private Scanner sc;

    public Teclado(){
        sc = new Scanner(System.in);
    }
    //GETTERS
    public String leerString(){
        return sc.nextLine();
    }
    public int leerInt(){
        int dato;
        dato = sc.nextInt();
        sc.nextLine();
        return dato;
    }
    public double leerDouble(){
        double datoDecimal;
        datoDecimal = sc.nextDouble();
        sc.nextLine();
        return datoDecimal;
    }
    public void cerrarScanner(){
        sc.close();
    }
}