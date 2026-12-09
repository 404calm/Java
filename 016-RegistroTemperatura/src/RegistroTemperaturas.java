import java.util.ArrayList;

public class RegistroTemperaturas {
    private ArrayList<Temperatura> listaTemperaturas;

    public RegistroTemperaturas() {
        listaTemperaturas = new ArrayList<>();
    }

    public void setTemperatura(Temperatura temperatura) {
        listaTemperaturas.add(temperatura);
    }

    public Temperatura getTemperatura(Fecha fecha) {
        for (Temperatura t : listaTemperaturas) {
            if (t.getFecha().comparar(fecha))
                return t;
        }
        return null;
    }

    public void modificarTemperatura(Fecha fechaModificar, int nuevaTempMin, int nuevaTempMax) {
        boolean encontrado = false;
        for (Temperatura t : listaTemperaturas) {
            if (t.getFecha().comparar(fechaModificar)) {
                t.setTempMin(nuevaTempMin);
                t.setTempMax(nuevaTempMax);
                encontrado = true;
            }
        }
        if (encontrado == false) {
            System.out.print("La fecha no se encontro");
        }
    }

    public void getPromedioMensual(int anoPromedio, int mesPromedio){
        int contadorTemperaturas = 0;
        int sumaTotal = 0;
        for (Temperatura t : listaTemperaturas) {
            if ((t.getFecha().getAno() == anoPromedio && t.getFecha().getMes() == mesPromedio)){
                sumaTotal += t.getTempMax() + t.getTempMin();
                contadorTemperaturas +=2;
            }
        }
        if (contadorTemperaturas> 0){
            int promedioTemperatura = sumaTotal / contadorTemperaturas;
            System.out.print("\nEl promedio del mes " + mesPromedio + " del año " + anoPromedio + ":" + promedioTemperatura);
        }else 
            System.out.print("Error promedio");

    }

}
