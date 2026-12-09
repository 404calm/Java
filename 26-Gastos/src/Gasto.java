import java.io.Serializable;
import java.util.Date;

public class Gasto implements Serializable{
    private double cantidad;
    private Date fecha;
    private String concepto, categoria;

    public Gasto(String categoria, String concepto, Date fecha, double cantidad){
        this.categoria = categoria;
        this.concepto = concepto;
        this.fecha = fecha;
        this.cantidad = cantidad;
    }
    //SETTERS
    public void setCategoria(String categoria){
        this.categoria = categoria;
    }
    public void setConcepto(String concepto){
        this.concepto = concepto;
    }
    public void setFecha(Date fecha){
        this.fecha = fecha;
    }
    public void setCantidad(double cantidad){
        this.cantidad = cantidad;
    }
    //GETTERS
    public String getCategoria(){
        return categoria;
    }
    public String getConcepto(){
        return concepto;
    }
    public Date getFecha(){
        return fecha;
    }
    public double getCantidad(){
        return cantidad;
    }
    //METODOS PROPIOS
    @Override 
    public String toString(){
        return "Categoria: "+ categoria + ", Concepto: "+ concepto + ", Fecha:" + fecha + ", Cantidad:" + cantidad;
    }


    
}
