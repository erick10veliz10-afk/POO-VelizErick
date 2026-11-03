package ec.edu.epn.poo.lab4;

public class Producto {
	String nombre;     // atributos: el estado de cada objeto
    double precio;
    int stock;
    String categoria;  // Desafío 2
	public Producto(String nombre, double precio, int stock, String categoria) {
	
		this.nombre = nombre;
		this.precio = precio;
		this.stock = stock;
		this.categoria = categoria;
	}

}