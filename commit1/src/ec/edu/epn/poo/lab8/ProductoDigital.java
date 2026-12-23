package ec.edu.epn.poo.lab8;

public class ProductoDigital extends Producto {
	private final String codigoCanje;

	public ProductoDigital(String nombre, double precio, String codigoCanje) {
		// TODO 1a: llamar al constructor de Producto (ya no hay stock)
		super(nombre, precio);
		this.codigoCanje = codigoCanje;
	}

	public String getCodigoCanje() {
		return codigoCanje;
	}

	// Lab S8 · Parte IV: sin throws. Una tarjeta nunca se queda sin stock:
	// lanza menos que el padre, y eso está permitido
	@Override
	public void vender(int cantidad) {
		if (cantidad <= 0) {
			throw new IllegalArgumentException("Cantidad inválida: " + cantidad);
		}
	}

	@Override
	public boolean isAgotado() {
		return false;          // una tarjeta digital nunca se agota
	}

	@Override
	public String getDisponibilidad() {
		return "digital";
	}

	// TODO 1c: toString(): super.toString() + " · digital"
	@Override
	public String toString() {
		return super.toString() + " · digital";
	}
}
