public class Vuelo {
    private String numeroVuelo, origen, destino;
    private int asientosDisponible;
    
    public Vuelo (String numeroVuelo, String origen, String destino, int asientosDisponible){
        this.numeroVuelo = numeroVuelo;
        this.origen = origen;
        this.destino = destino;
        this.asientosDisponible = asientosDisponible;
    }

    /*public Vuelo(){

    }*/
//SETTERS
    public void setNumeroVuelo (String numeroVuelo) {
        this.numeroVuelo = numeroVuelo;
    }
    public void setOrigen (String origen) {
        this.origen = origen;
    }
    public void setDestino (String destino) {
        this.destino = destino;
    }
    public void setAsientosDisponible (int asientosDisponible) {
        this.asientosDisponible = asientosDisponible;
    }
//GETTERS
    public String getNumeroVuelo(){
        return numeroVuelo;
    } 
    public String getOrigen(){
        return origen;
    } 
    public String getDestino(){
        return destino;
    } 
    public int getAsientosDisponibles(){
        return asientosDisponible;
    } 
//METODOS
    public void reservarAsiento(){
        if (asientosDisponible>= 1){
            asientosDisponible -= 1;
            System.out.println("Se ha reservado correctamente en el vuelo");
        }
        else {
            System.out.println("No hay asientos disponibles");
        }
    }
    public void liberarAsiento(){
        asientosDisponible += 1;
    }

    public String mostrarInfoVuelo(){
        String infoVuelo = "\nNumero de vuelo: "+ numeroVuelo + " -Origen: " + origen +" -Destino: " + destino + " - Asientos Disponibles: " + asientosDisponible;
        return infoVuelo;
    }


}
    /*@Override
    public String toString() {
        String infoVuelo = "Numero de Vuelo: " + numeroVuelo + "\n Origen: " + origen +"\n";
        infoVuelo += "Destino: " + destino + "\n Asientos Disponibles: " + asientosDisponible;
        return infoVuelo;
    }*/


