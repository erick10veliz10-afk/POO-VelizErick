package ec.edu.epn.poo.lab8;

// Lab S7 · Desafío 1: un tipo nuevo sin tocar la caja
public class ProductoMayoreo extends ProductoFisico {
	private final int unidadesMayoreo;      // desde cuántas unidades hay descuento
	private final double descuentoMayoreo;  // p. ej. 0.20 = 20 %

	public ProductoMayoreo(String nombre, double precio, int stock,
			int unidadesMayoreo, double descuentoMayoreo) {
		super(nombre, precio, stock);       // ProductoFisico valida precio y stock
		if (unidadesMayoreo < 2) {
			throw new IllegalArgumentException(
					"Unidades de mayoreo inválidas: " + unidadesMayoreo);
		}
		if (descuentoMayoreo <= 0 || descuentoMayoreo >= 1) {
			throw new IllegalArgumentException(
					"Descuento de mayoreo inválido: " + descuentoMayoreo);
		}
		this.unidadesMayoreo = unidadesMayoreo;
		this.descuentoMayoreo = descuentoMayoreo;
	}

	public int getUnidadesMayoreo() {
		return unidadesMayoreo;
	}

	public double getDescuentoMayoreo() {
		return descuentoMayoreo;
	}

	@Override
	public double calcularSubtotal(int cantidad) {
		double subtotal = super.calcularSubtotal(cantidad);   // precio × cantidad
		if (cantidad >= unidadesMayoreo) {
			return subtotal * (1 - descuentoMayoreo);
		}
		return subtotal;
	}
}
