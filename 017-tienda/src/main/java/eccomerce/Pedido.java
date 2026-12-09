package eccomerce;

import java.time.LocalDateTime;

public class Pedido {
    private Cliente cliente;
    private LocalDateTime fecha;
    private String estado;
    private double importe;

    public Pedido(Cliente cliente, LocalDateTime fecha, String estado, double importe){
        this.cliente = cliente;
        this.fecha = fecha;
        this.estado = estado;
        this.importe = importe;
    }
    //SETTERS
    public void setCliente(Cliente cliente){
        this.cliente = cliente;
    }
    public void setFecha(LocalDateTime fecha){
        this.fecha = fecha;
    }
    public void setEstado(String estado){
        this.estado = estado;
    }
    public void setImporte(double importe){
        this.importe = importe;
    }
    //GETTERS
    public Cliente getCliente(){
        return cliente;
    }
    public LocalDateTime getFecha(){
        return fecha;
    }
    public String getEstado(){
        return estado;
    }
    public double getImporte(){
        return importe;
    }
    //METODOSPP
    @Override
    public String toString(){
        String infoPedido = " Cliente:" + cliente + " Fecha:" + fecha + " Estado:" + estado + " Importe:" + importe;
        return infoPedido;
    }
    
}
