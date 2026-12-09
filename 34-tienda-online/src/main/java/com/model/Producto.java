package com.model;

public class Producto {
	private int idProd;
	private String nombre;
	private String descripcion;
	private double precio;
	private int stock;

	public Producto() {
	}

	public Producto(int idProd, String nombre, String descripcion, double precio, int stock) {
		this.idProd = idProd;
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.precio = precio;
		this.stock = stock;
	}

	// SETTERS
	public void setIdProd(int idProd) {
		this.idProd = idProd;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	// GETTERS
	public int getIdProd() {
		return idProd;
	}

	public String getNombre() {
		return nombre;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public double getPrecio() {
		return precio;
	}

	public int getStock() {
		return stock;
	}

	// METODOS PROPIOS
	@Override
	public String toString() {
		return "Producto [idProd=" + idProd + ", nombre=" + nombre + ", precio=" + precio + ", stock=" + stock + "]";
	}

}
