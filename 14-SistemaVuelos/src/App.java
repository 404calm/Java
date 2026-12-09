
import java.util.Scanner;
import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        ArrayList<Vuelo> listaDeVuelos = new ArrayList<>();
        ArrayList<Reserva> listaDeReservas = new ArrayList<>();

        int contadorReserva = 0;
        Vuelo bilbao = new Vuelo("A111", "bilbao", "madrid", 2);

        listaDeVuelos.add(new Vuelo("A111", "Bilbao", "Madrid", 1));
        listaDeVuelos.add(new Vuelo("B222", "Malaga", "Murcia", 1));
        listaDeVuelos.add(new Vuelo("C333", "Barcelona", "Salamanca", 1));
        int opc;
        do {
            opc = menu(sc);
            switch (opc) {
                case 1:
                    System.out.println("Vuelos disponibles: ");
                    for (int i = 0; i < listaDeVuelos.size(); i++) {
                        System.out.println((i + 1) + ". " +
                        listaDeVuelos.get(i).mostrarInfoVuelo());
                    }
                    break;
                case 2:
                    System.out.println("Vuelos disponibles: ");
                    for (int i = 0; i < listaDeVuelos.size(); i++) {
                        System.out.println((i + 1) + ". " +
                        listaDeVuelos.get(i).mostrarInfoVuelo());
                    }
                    System.out.println("Que vuelo desea reservar?: ");
                    int indiceDeVuelo = sc.nextInt();
                    sc.nextLine();
                    Vuelo vueloSeleccionado = listaDeVuelos.get(indiceDeVuelo - 1);

                    if (vueloSeleccionado.getAsientosDisponibles() <= 0) {
                        System.out.println("No hay asientos disponibles");
                    }

                    else {
                        contadorReserva++;
                        int numeroReserva = contadorReserva;

                        System.out.println("Dime el nombre del pasajero: ");
                        String nombrePasajero = sc.nextLine();

                        System.out.println("Dime el numero de pasaporte: ");
                        String numeroPasaporte = sc.nextLine();

                        Reserva nuevaReserva = new Reserva(numeroReserva, nombrePasajero, numeroPasaporte,
                                vueloSeleccionado);
                        listaDeReservas.add(nuevaReserva);
                        vueloSeleccionado.reservarAsiento();
                        System.out.print("Numero de reserva: " + contadorReserva);
                        nuevaReserva.mostrarInfoReserva();
                    }
                    break;
                case 3:
                    Reserva reservaEncontrada = null;
                    System.out.println("3. Ver detalles de una reserva");
                    System.out.println("Cual es tu numero de reserva?: ");
                    int buscarReserva = sc.nextInt();
                    sc.nextLine();

                    for (Reserva r : listaDeReservas) {
                        if (r.getNumeroReserva() == buscarReserva) {
                            reservaEncontrada = r;
                            break;
                        }
                    }
                    if (reservaEncontrada != null) {
                        System.out.println("Reserva encontrada: ");
                        reservaEncontrada.mostrarInfoReserva();
                    } else {
                        System.out.println("Reserva no encontrada");
                    }
                    break;
                case 4:
                    Reserva reservaCancelada = null;
                    System.out.println("Cual es tu numero de reserva?: ");
                    int buscarCancelacion = sc.nextInt();
                    sc.nextLine();

                    for (Reserva r : listaDeReservas) {
                        if (r.getNumeroReserva() == buscarCancelacion) {
                            reservaCancelada = r;
                            break;
                        }
                    }
                    if (reservaCancelada != null) {
                        System.out.println("Reserva cancelada: ");
                        reservaCancelada.mostrarInfoReserva();
                        listaDeReservas.remove(reservaCancelada);
                        reservaCancelada.getVuelo().liberarAsiento();

                    } else {
                        System.out.println("Reserva no encontrada");
                    }
                    break;

                default:
                    System.out.println("404 ");
                    break;
            }
        } while (opc != 0);
        sc.close();
    }

    public static int menu(Scanner sc) {
        System.out.println("\n====MENU====");
        System.out.println("1. Ver vuelos disponibles ");
        System.out.println("2. Realizar reserva");
        System.out.println("3. Ver detalles de una reserva");
        System.out.println("4. Cancelar reserva");
        System.out.println("0. Salir");
        return Integer.parseInt(sc.nextLine());
    }
}
