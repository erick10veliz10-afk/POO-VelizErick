package ec.edu.epn.poo.lab8;

public class PruebaPolimorfismo {
	static int ok = 0;
	static int fallas = 0;

	static void verificar(String caso, boolean condicion) {
		if (condicion) {
			ok++;
			System.out.println("OK " + caso);
		} else {
			fallas++;
			System.out.println("FALLA " + caso);
		}
	}

	public static void main(String[] args) {
		Producto[] catalogo = {
			new ProductoFisico("Cuaderno", 2.50, 10),
			new ProductoPerecible("Yogur", 1.20, 8, 2),
			new ProductoDigital("Tarjeta", 10.00, "EPN-2026")
		};
		Producto c = catalogo[0];
		Producto y = catalogo[1];
		Producto t = catalogo[2];
		verificar("1. un Producto[] acepta los tres tipos", catalogo.length == 3);
		verificar("2. el cuaderno cobra 2 x 2.50 = 5.00",
				Math.abs(c.calcularSubtotal(2) - 5.00) < 1e-9);
		verificar("3. el yogur, visto como Producto, cobra 1.68",
				Math.abs(y.calcularSubtotal(2) - 1.68) < 1e-9);

		// TODO 3: casos 4 y 5. La tarjeta vende sin stock: t.vender(1)
		//         es true y t.isAgotado() es false
		boolean lanzo = false;
		try {
			t.vender(1);                     // la referencia es Producto: hay que atrapar
		} catch (StockInsuficienteException e) {
			lanzo = true;
		}
		verificar("4. la tarjeta vende sin stock", !lanzo);
		verificar("5. la tarjeta nunca está agotada", !t.isAgotado());

		// TODO 4: caso 6. getDisponibilidad(): "10" para el cuaderno y
		//         "digital" para la tarjeta (compare con equals)
		verificar("6. disponibilidad: \"10\" el cuaderno y \"digital\" la tarjeta",
				c.getDisponibilidad().equals("10")
				&& t.getDisponibilidad().equals("digital"));

		// TODO 5: caso 7. Sobrecarga: y.calcularSubtotal(2, 0.10) = 1.512
		//         (el compilador elige la firma; la JVM, el cuerpo del yogur)
		verificar("7. sobrecarga: 2 yogures con 10 % extra = 1.512",
				Math.abs(y.calcularSubtotal(2, 0.10) - 1.512) < 1e-9);

		// TODO 6: caso 8. Recorra el catálogo con un for-each, sume
		//         p.calcularSubtotal(2) de cada producto y verifique 26.68
		double suma = 0;
		for (Producto p : catalogo) {
			suma += p.calcularSubtotal(2);   // cada objeto responde a su manera
		}
		verificar("8. el catálogo suma 5.00 + 1.68 + 20.00 = 26.68",
				Math.abs(suma - 26.68) < 1e-9);

		verificar("9. la tarjeta no es un ProductoFisico",
				!(t instanceof ProductoFisico));
		verificar("10. el yogur se presenta con sus días",
				y.toString().endsWith("vence en 2 días"));
		System.out.printf("%n%d OK · %d FALLA%n", ok, fallas);
	}
}
