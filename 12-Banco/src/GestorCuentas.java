import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;

public class GestorCuentas {
    private HashMap<Integer, Cuenta> cuentas = new HashMap<>();
    private String fichero = "ficheroCuentas.txt";

    public GestorCuentas(){
        cargar();
    }

    public Cuenta crearCuenta(String nombre, double saldo) throws ValorInvalidoExcepcion {
        if (saldo <= 0) {
            throw new ValorInvalidoExcepcion("El saldo inicial tiene que ser mayor que 0.");
        } else {
            int maximo = 0;
            for (Integer numeroCuenta : cuentas.keySet()) {
                if (numeroCuenta > maximo) {
                    maximo = numeroCuenta;
                }
            }
            int nuevoNumeroCuenta = maximo + 1;
            Cuenta cuenta = new Cuenta(nuevoNumeroCuenta, nombre, saldo);
            cuentas.put(nuevoNumeroCuenta, cuenta);
            guardar();
            return cuenta;
        }
    }

    public Cuenta buscarCuenta(int numero) throws ValorInvalidoExcepcion {
        if (cuentas.containsKey(numero)) {
            return cuentas.get(numero);
        } else {
            throw new ValorInvalidoExcepcion("El numero de cuenta no coincide con ninguno almacenado.");
        }
    }

    public void ingresar(int numero, double cantidad) throws ValorInvalidoExcepcion {
        Cuenta cuentaDepositar = buscarCuenta(numero);
        cuentaDepositar.depositar(cantidad);
        guardar();
    }

    public void sacar(int numero, double cantidad) throws ValorInvalidoExcepcion {
        Cuenta cuentaRetirar = buscarCuenta(numero);
        cuentaRetirar.retirar(cantidad);
        guardar();
    }

    public void guardar() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(fichero))) {
            for (Cuenta c : cuentas.values()) {
                pw.println(c.getNumeroCuenta() + ";" + c.getNombre() + ";" + c.getSaldo());
            }
        } catch (IOException e) {
            System.out.println("No se pudo guardar: " + e.getMessage());
        }
    }

    private void cargar() {
        File f = new File(fichero);
        if (!f.exists()) {
            return;
        } else {
            try (BufferedReader br = new BufferedReader(new FileReader(f))) {
                String linea;
                while ((linea = br.readLine()) != null) {
                    String[] partes = linea.split(";");
                    int numeroCuenta = Integer.parseInt(partes[0]);
                    String nombre = partes[1];
                    double saldo = Double.parseDouble(partes[2]);
                    Cuenta c = new Cuenta(numeroCuenta, nombre, saldo);
                    cuentas.put(numeroCuenta, c);
                }
            } catch (IOException e) {
                System.out.println("No se pudo cargar: " + e.getMessage());
            }
        }
    }
}
