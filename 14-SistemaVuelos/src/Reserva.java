public class Reserva {
    private String nombrePasajero, numeroPasaporte;
    private int numeroReserva;
    private Vuelo vuelo;

    public Reserva(int nuevaReserva, String nombrePasajero, String numeroPasaporte, Vuelo vuelo) {
        this.nombrePasajero = nombrePasajero;
        this.numeroPasaporte = numeroPasaporte;
        this.numeroReserva = nuevaReserva;
        this.vuelo = vuelo;
    }

    // setters
    public void setNumeroReserva(int numeroReserva) {
        this.numeroReserva = numeroReserva;
    }

    public void setNombrePasajero(String nombrePasajero) {
        this.nombrePasajero = nombrePasajero;
    }

    public void setNumeroPasaporte(String numeroPasaporte) {
        this.numeroPasaporte = numeroPasaporte;
    }

    public void setVuelo(Vuelo vuelo) {
        this.vuelo = vuelo;
    }

    // getters
    public int getNumeroReserva() {
        return numeroReserva;
    }

    public String getNombrePasajero() {
        return nombrePasajero;
    }

    public String getNumeroPaasaporte() {
        return numeroPasaporte;
    }

    public Vuelo getVuelo() {
        return vuelo;
    }

    // metodos propios
    public void mostrarInfoReserva() {
        System.out.println("Numero de reserva: " + numeroReserva);
        System.out.println("Nombre Pasajero: " + nombrePasajero);
        System.out.println("Numero Pasaporte: " + numeroPasaporte);
        System.out.println(vuelo.mostrarInfoVuelo());
    }

    /*
     * @Override
     * public String toString() {
     * String infoReserva = "\nNumero de reserva: "+ numeroReserva +
     * "\nNombre Pasajero: " + nombrePasajero + "\nNumero Pasaporte: " +
     * numeroPasaporte;
     * infoReserva += "\nVuelo: " + vuelo;
     * return infoReserva;
     * }
     */

}
