package ec.edu.epn.poo.lab8;

public class ProductoPerecible extends ProductoFisico {
	public static final int DIAS_ALERTA = 3;
	public static final double DESCUENTO_POR_VENCER = 0.30;   // 30 %

	private int diasParaVencer;

	public ProductoPerecible(String nombre, double precio, int stock,
			int diasParaVencer) {
		super(nombre, precio, stock);            // el padre valida lo suyo
		if (diasParaVencer < 0) {                // el hijo valida lo suyo
			throw new IllegalArgumentException(
					"Días inválidos: " + diasParaVencer);
		}
		this.diasParaVencer = diasParaVencer;
	}

	public ProductoPerecible(String nombre, double precio, int diasParaVencer) {
		this(nombre, precio, 0, diasParaVencer);
	}

	public int getDiasParaVencer() {
		return diasParaVencer;
	}

	public boolean estaPorVencer() {
		return diasParaVencer <= DIAS_ALERTA;
	}

	// Lab S8 · Parte IV: vender() ahora lanza una verificada. Aquí se
	// vende justo lo que hay, así que el fallo no debería ocurrir: si
	// ocurre, es un error de programación (no verificada)
	public void descartar() {
		if (getStock() == 0) {
			return;                                   // nada que descartar
		}
		try {
			vender(getStock());
		} catch (StockInsuficienteException e) {
			throw new IllegalStateException(e);
		}
	}

	@Override
	public double calcularSubtotal(int cantidad) {
		double subtotal = super.calcularSubtotal(cantidad);   // el del padre
		if (estaPorVencer()) {
			return subtotal * (1 - DESCUENTO_POR_VENCER);
		}
		return subtotal;
	}

	@Override
	public String toString() {
		return super.toString() + " · vence en " + diasParaVencer + " días";
	}
}
