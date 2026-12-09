public class Temperatura {
    private Fecha fecha;
    private int tempMin, tempMax;
    
    public Temperatura (Fecha fecha, int tempMin, int tempMax){
        this.fecha = fecha;
        this.tempMin = tempMin;
        this.tempMax = tempMax;
    }
    //SETTERS
    public void setFecha(Fecha fecha){
        this.fecha = fecha;
    }
    public void setTempMin(int tempMin){
        this.tempMin = tempMin;
    }
    public void setTempMax(int tempMax){
        this.tempMax = tempMax;
    }
    //GETTERS
    public Fecha getFecha(){
        return fecha;
    }
    public int getTempMin(){
        return tempMin;
    }
    public int getTempMax(){
        return tempMax;
    }
    @Override
    public String toString() {
        String mostrarInfoDia = "-Fecha: " + fecha + " -Temperatura Minima: " + tempMin + " -Tempereratura Maxima: " + tempMax;
        return mostrarInfoDia;
    }


}