public class Reserva {
    private String nombrePasajero;
    private String numeroPasaporte;
    private Vuelo vuelo;

    public Reserva(String nombrePasajero, String numeroPasaporte, Vuelo vuelo) {
        this.nombrePasajero = nombrePasajero;
        this.numeroPasaporte = numeroPasaporte;
        this.vuelo = vuelo;
    }

    public void mostrarInformacionReserva() {
        System.out.println("=== INFORMACION DE LA RESERVA ===");
        System.out.println("- Nombre del Pasajero: " + nombrePasajero);
        System.out.println("- Numero de Pasaporte: " + numeroPasaporte);
        vuelo.mostrarInformacionVueloSimple();
    }

    public String getNombrePasajero() {
        return nombrePasajero;
    }

    public String getNumeroPasaporte() {
        return numeroPasaporte;
    }

    public Vuelo getVuelo() {
        return vuelo;
    }
}
