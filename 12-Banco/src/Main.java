import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        GestorCuentas gc = new GestorCuentas();

        Scanner sc = new Scanner(System.in);

        int opc = 0;

        while (opc != 5) {
            try {
                menu();
                opc = sc.nextInt();
                sc.nextLine();
                switch (opc) {
                    case 1:
                        System.out.println("--CREAR CUENTA--");
                        System.out.println("Cual es el nombre de la cuenta?");
                        String nombre = sc.nextLine();
                        System.out.println("Cual es el saldo inicial?");
                        double saldo = sc.nextDouble();
                        sc.nextLine();
                        Cuenta cuentaCrear = gc.crearCuenta(nombre, saldo);
                        System.out.println("Numero de Cuenta: " + cuentaCrear.getNumeroCuenta());
                        System.out.println("Nombre: " + cuentaCrear.getNombre());
                        System.out.println("Saldo: " + cuentaCrear.getSaldo());
                        break;
                    case 2:
                        System.out.println("--DEPOSITAR--");
                        System.out.println("Cual es tu numero de cuenta?");
                        int numeroCuentaDepositar = sc.nextInt();
                        sc.nextLine();
                        gc.buscarCuenta(numeroCuentaDepositar);
                        System.out.println("Cuanto quieres depositar?");
                        double cantidadDepositar = sc.nextDouble();
                        gc.ingresar(numeroCuentaDepositar, cantidadDepositar);
                        Cuenta cuentaDepositar = gc.buscarCuenta(numeroCuentaDepositar);
                        System.out.println("Numero de Cuenta: " + cuentaDepositar.getNumeroCuenta());
                        System.out.println("Nombre: " + cuentaDepositar.getNombre());
                        System.out.println("Saldo: " + cuentaDepositar.getSaldo());
                        break;
                    case 3:
                        System.out.println("--RETIRAR--");
                        System.out.println("Cual es tu numero de cuenta?");
                        int numeroCuentaRetirar = sc.nextInt();
                        sc.nextLine();
                        gc.buscarCuenta(numeroCuentaRetirar);
                        System.out.println("Cuanto quieres retirar?");
                        double cantidadRetirar = sc.nextDouble();
                        gc.sacar(numeroCuentaRetirar, cantidadRetirar);
                        Cuenta cuentaRetirar = gc.buscarCuenta(numeroCuentaRetirar);
                        System.out.println("Numero de Cuenta: " + cuentaRetirar.getNumeroCuenta());
                        System.out.println("Nombre: " + cuentaRetirar.getNombre());
                        System.out.println("Saldo: " + cuentaRetirar.getSaldo());
                        break;
                    case 4:
                        System.out.println("--COMPROBAR BALANCE--");
                        System.out.println("Cual es tu numero de cuenta?");
                        int numeroCuentaBuscar = sc.nextInt();
                        sc.nextLine();
                        Cuenta cuentaBuscar = gc.buscarCuenta(numeroCuentaBuscar);
                        System.out.println("Numero de Cuenta: " + cuentaBuscar.getNumeroCuenta());
                        System.out.println("Nombre: " + cuentaBuscar.getNombre());
                        System.out.println("Saldo: " + cuentaBuscar.getSaldo());
                        break;
                    case 5:
                        System.out.println("Saliendo del programa...");
                        break;
                    default:
                        System.out.println("Opción no válida");
                }
            } catch (ValorInvalidoExcepcion e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        sc.close();
    }

    public static void menu() {
        System.out.println("Bienvenido al menu del Banco");
        System.out.println("1. Crear Cuenta");
        System.out.println("2. Deposito");
        System.out.println("3. Retirar");
        System.out.println("4. Comprobar Balance");
        System.out.println("5. Salir");
    }
}
