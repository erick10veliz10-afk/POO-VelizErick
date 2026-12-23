package ec.edu.epn.poo.lab8;

import java.util.Locale;

// Lab S7 · Parte VI: lo que solo tienen los productos físicos (el stock)
public class ProductoFisico extends Producto {
	private int stock;

	public ProductoFisico(String nombre, double precio, int stock) {
		super(nombre, precio);                       // el padre valida el precio
		if (stock < 0) {                             // el hijo valida el stock
			throw new IllegalArgumentException("Stock inválido: " + stock);
		}
		this.stock = stock;
	}

	public ProductoFisico(String nombre, double precio) {
		this(nombre, precio, 0);                     // sin stock inicial
	}

	public int getStock() {
		return stock;
	}

	// Lab S8 · Desafío 1: reponer también avisa (no verificada)
	public void reponer(int cantidad) {
		if (cantidad <= 0) {
			throw new IllegalArgumentException("Cantidad a reponer inválida: " + cantidad);
		}
		stock += cantidad;
	}

	// Lab S8 · Parte IV: dos fallos, dos tipos de excepción
	@Override
	public void vender(int cantidad) throws StockInsuficienteException {
		if (cantidad <= 0) {                              // error de quien llama
			throw new IllegalArgumentException("Cantidad inválida: " + cantidad);
		}
		if (cantidad > stock) {                           // situación recuperable
			throw new StockInsuficienteException(getNombre(), cantidad, stock);
		}
		stock -= cantidad;
	}

	@Override
	public boolean isAgotado() {
		return stock == 0;
	}

	@Override
	public String getDisponibilidad() {
		return String.valueOf(stock);
	}

	@Override
	public String toString() {
		return String.format(Locale.US, "%s ($%.2f, stock %d)",
				getNombre(), getPrecio(), stock);
	}
}
