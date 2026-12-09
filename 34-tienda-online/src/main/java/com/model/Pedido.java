package com.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Pedido {
    private int idPedido;
    private Cliente cliente;
    private Date fecha;
    private String estado;
    private double total;
    private List<DetallePedido> detalles;

    public Pedido() {
        detalles = new ArrayList<>();

    }

    public Pedido(int idPedido, Cliente cliente, Date fecha, String estado, double total) {
        this.idPedido = idPedido;
        this.cliente = cliente;
        this.fecha = fecha;
        this.estado = estado;
        this.total = total;

        detalles = new ArrayList<>();
    }

    // SETTERS
    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    // GETTERS
    public int getIdPedido() {
        return idPedido;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Date getFecha() {
        return fecha;
    }

    public String getEstado() {
        return estado;
    }

    public double getTotal() {
        return total;
    }

    public List<DetallePedido> getDetalles() {
        return detalles;
    }

    // METODOS PROPIOS
    public void calcularTotal() {
        total = 0;
        for (DetallePedido d : detalles) {
            total += d.getSubtotal();
        }
    }

    public void agregarDetallePedido(DetallePedido detalle) {
        detalles.add(detalle);
        calcularTotal();
    }

    @Override
    public String toString() {
        return "Pedido [idPedido=" + idPedido + ", Cliente=" + cliente + ", Fecha=" + fecha + ", Estado=" + estado
                + ", Total=" + total + "]";
    }
}
