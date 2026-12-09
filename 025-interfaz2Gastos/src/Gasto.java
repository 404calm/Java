/*hashmap para almacenar  gastos por categoria
clases necesarias para representar gastos y categorias 
agregar nuevo gasto catnidad categoria fecha
visualizar lista de gastos 
mostrar suma por categoria
cargar datos precios */
import java.util.Date;

public class Gasto{
    private String concepto;
    private Date fecha;
    private double cantidad;

    public Gasto(String concepto, double cantidad, Date fecha){
        this.concepto = concepto;
        this.cantidad = cantidad;
        this.fecha = fecha;
    }
    //SETTERS
    public void setConcepto(String concepto){
        this.concepto = concepto;
    }
    public void setCantidad(double cantidad){
        this.cantidad = cantidad;
    }
    public void setFecha(Date fecha){
        this.fecha = fecha;
    }
    //GETTERS
    public String getConcepto(){
        return concepto;
    }
    public double getCantidad(){
        return cantidad;
    }
    public Date getFecha(){
        return fecha;
    }
    //METODOS PROPIOS
    @Override
    public String toString(){
        return "Concepto: " +concepto+ " /Cantidad: " +cantidad+ " /Fecha: " + fecha;
    }

}