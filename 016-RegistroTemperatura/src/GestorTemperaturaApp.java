/*9. Registro de Temperaturas
Desarrolla un programa que:


Guarde registros de temperatura diaria (fecha, temperatura máxima y mínima)
Use RandomAccessFile para permitir acceso aleatorio
Implementar funciones para:
Añadir nuevo registro
Modificar temperatura de una fecha específica
Consultar temperaturas por fecha
Calcular promedio de temperaturas por mes

Temperatura.java:

RegistroTemperaturas.java:

GestorTemperaturasApp.java:
 */
import java.util.Scanner;

public class GestorTemperaturaApp {
    static Scanner sc = new Scanner(System.in);
    static RegistroTemperaturas nuevoRegistroTemperatura = new RegistroTemperaturas();
    public static void main(String[] args) throws Exception {
        
        Fecha fecha1 = new Fecha(1995, 06, 01);
        Fecha fecha2 = new Fecha(1995, 06, 02);
        Fecha fecha3 = new Fecha(1995, 06, 03);
        Fecha fecha4 = new Fecha(2026, 01, 01);
        Fecha fecha5 = new Fecha(2026, 01, 02);
        Fecha fecha6 = new Fecha(2026, 01, 03);
        Temperatura temperatura1 = new Temperatura(fecha1, 10, 20);
        Temperatura temperatura2 = new Temperatura(fecha2, 11, 21);
        Temperatura temperatura3 = new Temperatura(fecha3, 22, 22);
        Temperatura temperatura4 = new Temperatura(fecha4, 20, 30);
        Temperatura temperatura5 = new Temperatura(fecha5, 21, 31);
        Temperatura temperatura6 = new Temperatura(fecha6, 22, 32);

        

        nuevoRegistroTemperatura.setTemperatura(temperatura1);
        nuevoRegistroTemperatura.setTemperatura(temperatura2);
        nuevoRegistroTemperatura.setTemperatura(temperatura3);
        nuevoRegistroTemperatura.setTemperatura(temperatura4);
        nuevoRegistroTemperatura.setTemperatura(temperatura5);
        nuevoRegistroTemperatura.setTemperatura(temperatura6);

        menu();
        
    }

    public static void menu(){
        int opc = -1;
        do {
            System.out.println("\n=====MENU===== ");
            System.out.println("1. Añadir Registro ");
            System.out.println("2. Modificar Temperatura de una fecha");
            System.out.println("3. Consultar temperaturas por fecha");
            System.out.println("4. Calcular promedio de temperatura por mes");
            System.out.println("5. Cargar datos del archivo");
            System.out.println("6. Guardar datos en el archivo");
            System.out.println("0. SALIR");
            opc = sc.nextInt();
            sc.nextLine();
            switch (opc) {
                case 1: 
                    Fecha nuevaFecha = new Fecha(1, 1, 1);
                    System.out.println("Cual es la fecha?");
                    System.out.println("Año:");
                    int nuevoAno = sc.nextInt();
                    sc.nextLine();
                    nuevaFecha.setAno(nuevoAno);
                    System.out.println("Mes:");
                    int nuevoMes = sc.nextInt();
                    sc.nextLine();
                    nuevaFecha.setMes(nuevoMes);
                    System.out.println("Dia:");
                    int nuevoDia = sc.nextInt();
                    sc.nextLine();
                    nuevaFecha.setDia(nuevoDia);

                    System.out.println("Temperatura Minima:");
                    int nuevaTempMin = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Temperatura Maxima:");
                    int nuevaTempMax = sc.nextInt();
                    sc.nextLine();
                    Temperatura nuevaTemperatura = new Temperatura(nuevaFecha, nuevaTempMin, nuevaTempMax);
                    nuevoRegistroTemperatura.setTemperatura(nuevaTemperatura);
                    
                    break;

                case 2:
                    System.out.println("Cual es la fecha a modificar?");
                    System.out.println("Año:");
                    int anoModificar = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Mes:");
                    int mesModificar = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Dia:");
                    int diaModificar = sc.nextInt();
                    sc.nextLine();
                    Fecha fechaModificar = new Fecha(anoModificar, mesModificar, diaModificar);
                    System.out.println("Temperatura Minima:");
                    int modificarTempMin = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Temperatura Maxima:");
                    int modificarTempMax = sc.nextInt();
                    sc.nextLine();
                    nuevoRegistroTemperatura.modificarTemperatura(fechaModificar, modificarTempMin, modificarTempMax);
                    
                    break;
                
                case 3:
                    System.out.println("Que fecha quieres consultar?");
                    System.out.println("Año:");
                    int anoConsulta = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Mes:");
                    int mesConsulta = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Dia:");
                    int diaConsulta = sc.nextInt();
                    sc.nextLine();
                    Fecha fechaConsulta = new Fecha(anoConsulta, mesConsulta, diaConsulta);
                    System.out.print(nuevoRegistroTemperatura.getTemperatura(fechaConsulta));
                    
                    
                    break;
                
                case 4:
                    
                    System.out.println("Promedio de mes:");
                    System.out.println("Año:");
                    int anoPromedio = sc.nextInt();
                    System.out.println("Mes:");
                    int mesPromedio = sc.nextInt();
                    nuevoRegistroTemperatura.getPromedioMensual(anoPromedio, mesPromedio);
                    
                    break;
                case 5:

                    break;
                case 6:
                    
                    break;
            
                case 0:
                    System.out.println("Hasta la proxima");
                    
                    break;
                default:
                    System.out.println("ERROR MENU");
                    break;
            }

        } while (opc != 0);
        sc.close();
    }
}
