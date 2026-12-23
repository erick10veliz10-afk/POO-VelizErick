package ec.edu.epn.poo.lab8;

import java.util.Locale;

// Lab S7 · Parte VI: Producto pasa a ser abstracta. Guarda solo lo que
// tiene TODO lo que se vende: nombre, precio y el cálculo del subtotal.
public abstract class Producto {
	public static final double IVA = 0.15;   // constante de la clase
	private static int creados = 0;          // contador de la clase

	private final String nombre;
	private double precio;

	protected Producto(String nombre, double precio) {   // solo lo usan los hijos
		if (precio <= 0) {
			throw new IllegalArgumentException("Precio inválido: " + precio);
		}
		this.nombre = nombre;
		this.precio = precio;
		creados++;
	}

	public String getNombre() {
		return nombre;
	}

	public double getPrecio() {
		return precio;
	}

	public static int getCreados() {
		return creados;
	}

	public boolean setPrecio(double precio) {
		if (precio <= 0) {
			return false;   // se rechaza: nada cambia
		}
		this.precio = precio;
		return true;
	}

	public double calcularSubtotal(int cantidad) {
		return precio * cantidad;
	}

	// Parte V: sobrecarga. Misma orden, otra combinación de parámetros
	public double calcularSubtotal(int cantidad, double descuento) {
		return calcularSubtotal(cantidad) * (1 - descuento);
	}

	// El contrato: todo producto se vende y dice si está agotado,
	// pero cada hijo decide CÓMO
	public abstract void vender(int cantidad) throws StockInsuficienteException;

	public abstract boolean isAgotado();

	public abstract String getDisponibilidad();   // para el catálogo

	@Override
	public String toString() {
		return String.format(Locale.US, "%s ($%.2f)", nombre, precio);
	}
}
