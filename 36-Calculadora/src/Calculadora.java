public class Calculadora {
    public static void main(String[] args){
        if(args.length != 3){
            System.err.println("El numero de variables/argumentos es distinto de 3");
            System.exit(1);
        }
        try{
            String op = (args [0]);
            double num1 = Double.parseDouble(args[1]);
            double num2 = Double.parseDouble(args[2]);
            System.out.println(calcular(num1, num2, op));
        } catch(NumberFormatException e){
            System.err.println("Argumento no numerico: " + e.getMessage());
            System.exit(2);
        }
    }
    
    public static double calcular(double num1, double num2, String op) {
        switch (op) {
            case "+", "suma":
                return num1 + num2;

            case "-", "resta":
                return num1 - num2;

            case "*", "multiplica":
                return  num1 * num2;

            case "/", "divide":
                if (num2 == 0){
                    throw new IllegalArgumentException("No se puede dividir por cero");
                } else{
                    return num1 / num2;
                }
        
            default:
                throw new IllegalArgumentException("Operado no valido: " + op);
        }
    }
}
