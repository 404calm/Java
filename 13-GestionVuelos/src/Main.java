import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Vuelo> listaDeVuelos = new ArrayList<>();
        listaDeVuelos.add(new Vuelo("AA123", "Madrid", "Nueva York", 150, 150));
        listaDeVuelos.add(new Vuelo("BB456", "Barcelona", "Sidney", 100, 100));
        listaDeVuelos.add(new Vuelo("CC789", "BILBAO", "Hong Kong", 250, 250));

        HashMap<String, Reserva> mapaDeReservas = new HashMap<>();

        Scanner scanner = new Scanner(System.in);

        int contadorReservas = 1;

        int opcion = -1;

        while (opcion != 0) {

            System.out.println("\n=== SISTEMA DE GESTION DE VUELOS ===");
            System.out.println("1. Ver vuelos disponibles");
            System.out.println("2. Realizar reserva");
            System.out.println("3. Ver detalles de una reserva");
            System.out.println("4. Cancelar reserva");
            System.out.println("0. Salir");
            System.out.println(" ");
            System.out.print("Ingrese una opcion (1/2/3/4/0): ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:

                    System.out.println("\n--- VUELOS DISPONIBLES ---");
                    for (int i = 0; i < listaDeVuelos.size(); i++) {
                        System.out.print((i + 1) + ". ");
                        listaDeVuelos.get(i).mostrarInformacionVuelo();
                    }
                    break;
                case 2:
                    System.out.println("\n--- REALIZAR RESERVA ---");
                    System.out.println("Elige un vuelo de los siguientes vuelos disponibles:");
                    for (int i = 0; i < listaDeVuelos.size(); i++) {
                        System.out.print((i + 1) + ". ");
                        listaDeVuelos.get(i).mostrarInformacionVuelo();
                        System.out.println("Presiona 0 para volver atras");
                    }

                    System.out.print("Seleccione el numero del vuelo: ");
                    int indiceVuelo = scanner.nextInt();
                    scanner.nextLine();

                    if (indiceVuelo == 0) {
                        break;
                    }

                    if (indiceVuelo < 1 || indiceVuelo > listaDeVuelos.size()) {
                        System.out.println("Error. No existe ese vuelo.");
                        break;
                    }

                    Vuelo vueloSeleccionado = listaDeVuelos.get(indiceVuelo - 1);

                    if (vueloSeleccionado.getAsientosDisponibles() == 0) {
                        System.out.println("El vuelo esta completo.");
                        break;
                    }

                    System.out.print("Ingrese el nombre del pasajero: ");
                    String nombre = scanner.nextLine();

                    System.out.print("Ingrese el numero de pasaporte: ");
                    String pasaporte = scanner.nextLine();

                    vueloSeleccionado.reservarAsiento();

                    String codigo = "R" + String.format("%03d", contadorReservas);
                    contadorReservas++;

                    Reserva nuevaReserva = new Reserva(nombre, pasaporte, vueloSeleccionado);

                    mapaDeReservas.put(codigo, nuevaReserva);

                    System.out.println("Reserva confirmada - Código: " + codigo);
                    nuevaReserva.mostrarInformacionReserva();

                    break;
                case 3:
                    System.out.println("\n--- CONSULTAR RESERVA ---");
                    System.out.print("Ingrese el codigo de la reserva: ");
                    String codigoBusqueda = scanner.nextLine();

                    if (mapaDeReservas.containsKey(codigoBusqueda)) {
                        Reserva reservaEncontrada = mapaDeReservas.get(codigoBusqueda);

                        System.out.println("\n--- RESERVA ENCONTRADA ---");
                        reservaEncontrada.mostrarInformacionReserva();

                    } else {
                        System.out.println("No existe ninguna reserva con esa numeracion");
                    }
                    break;
                case 4:
                    System.out.println("\n --- CANCELAR RESERVA ---");
                    System.out.print("Ingrese el codigo de la reserva: ");
                    String codigoCancelar = scanner.nextLine();

                    if (mapaDeReservas.containsKey(codigoCancelar)) {
                        Reserva reservaEncontrada = mapaDeReservas.get(codigoCancelar);

                        System.out.println("\n ¿Desea cancelar la siguiente reserva? SI / NO");
                        reservaEncontrada.mostrarInformacionReserva();

                        String confirmar = scanner.nextLine();

                        if (confirmar.equals("SI")) {

                            Vuelo cancelarVuelo = reservaEncontrada.getVuelo();

                            cancelarVuelo.cancelarAsiento();

                            mapaDeReservas.remove(codigoCancelar);

                            System.out.println("Se ha cancelado con exito:");

                        } else {
                            System.out.println("Error");
                        }
                    } else {
                        System.out.println("No existe ninguna reserva con esa numeracion");
                    }
                    break;
                case 0:
                    System.out.println("¡Gracias por usar el sistema!");
                    break;
                default:
                    System.out.println("Error. Pruebe otra vez");
            }
        }

        scanner.close();
    }

}
