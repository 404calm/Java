public class Vuelo {
    private String numeroVuelo;
    private String origen;
    private String destino;
    private int asientosDisponibles;
    private int asientosTotales;

    public Vuelo(String numeroVuelo, String origen, String destino, int asientosDisponibles, int asientosTotales) {
        this.numeroVuelo = numeroVuelo;
        this.origen = origen;
        this.destino = destino;
        this.asientosDisponibles = asientosDisponibles;
        this.asientosTotales = asientosTotales;
    }

    public void reservarAsiento() {
        if (asientosDisponibles > 0) {
            asientosDisponibles = asientosDisponibles - 1;
            System.out.println("Se ha reservado 1 asiento");
        } else {
            System.out.println("El vuelo esta lleno");
        }
    }

    public void cancelarAsiento() {
        if (asientosDisponibles < asientosTotales) {
            asientosDisponibles = asientosDisponibles + 1;
            System.out.println("Se ha cancelado la reserva");
        } else {
            System.out.println("Error. No se puede cancelar la reserva el vuelo esta lleno");
        }
    }

    public void mostrarInformacionVuelo() {
        System.out.println("Informacion del Vuelo: ");
        System.out.println("- Numero de Vuelo: " + numeroVuelo);
        System.out.println("- Origen: " + origen);
        System.out.println("- Destino: " + destino);
        System.out.println("- Asientos Disponibles: " + asientosDisponibles);
    }

    public void mostrarInformacionVueloSimple() {
        System.out.println(
                "Informacion del Vuelo => Nº Vuelo: " + numeroVuelo + " Origen/Destino: " + origen + "/" + destino);
    }

    public int getAsientosDisponibles() {
        return asientosDisponibles;
    }
}
