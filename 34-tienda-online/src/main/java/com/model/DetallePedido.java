package com.model;

public class DetallePedido {
    private int idDetalle;
    private Producto producto;
    private int cantidad;
    private double precioUnitario, subtotal;

    public DetallePedido(int idDetalle, Producto producto, int cantidad, double precioUnitario) {
        this.idDetalle = idDetalle;
        this.producto = producto;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        calcularSubtotal();
    }

    // SETTERS
    public void setIdDetalle(int idDetalle) {
        this.idDetalle = idDetalle;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    // GETTERS
    public int getIdDetalle() {
        return idDetalle;
    }

    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public double getSubtotal() {
        return subtotal;
    }

    // METODOS PROPIOS
    public void calcularSubtotal() {
        subtotal = cantidad * precioUnitario;
    }

    @Override
    public String toString() {
        return "Detalle pedido [idDetalle=" + idDetalle + ", Producto=" + producto + ", Cantidad=" + cantidad
                + ", Precio Unitario=" + precioUnitario + ", Subtotal=" + subtotal + "]";
    }
}
