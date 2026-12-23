package ec.edu.epn.poo.lab8;

import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class CajaRegistradora {

	// TODO 1: leer un entero con try/catch (reutiliza Entrada, Parte III)
	private static int leerEntero(Scanner sc, String mensaje) {
		while (true) {
			System.out.print(mensaje);
			try {
				return sc.nextInt();
			} catch (InputMismatchException e) {
				System.out.println("Eso no es un número entero.");
				sc.next();                          // descarta el texto que no sirve
			}
		}
	}

	public static void main(String[] args) {
		// TODO 3: try-with-resources: el Scanner se cierra solo al salir
		try (Scanner sc = new Scanner(System.in)) {
            sc.useLocale(Locale.US);

            // Catálogo: un arreglo de objetos (cada producto es una sola cosa)
            Producto[] catalogo = {
                new ProductoFisico("Cuaderno", 2.50, 10),
                new ProductoFisico("Esfero",   0.75, 50),
                new ProductoFisico("Borrador", 0.40, 30),
                new ProductoFisico("Regla",    1.20),          // stock 0 con this(...)
                new ProductoFisico("Carpeta",  3.10,  8),
                new ProductoPerecible("Yogur", 1.20, 8, 2),  // desafío 3 del Lab S6
                new ProductoDigital("Tarjeta", 10.00, "EPN-2026"),  // Lab S7
                new ProductoMayoreo("Resaltador", 1.20, 40, 10, 0.20)   // desafío 1 del Lab S7
            };
            // Líneas de venta (desafío 1 del Lab S5) en lugar de int[] carrito
            LineaVenta[] lineas = new LineaVenta[20];
            int n = 0;                                   // líneas ocupadas
            int rechazados = 0;                          // TODO 4: pedidos rechazados
            System.out.println("Catálogo cargado: " + Producto.getCreados()
                    + " productos");

            int opcion;
            do {
                System.out.println();
                System.out.println("=== CAJA REGISTRADORA ===");
                System.out.println("1. Ver catálogo");
                System.out.println("2. Agregar producto");
                System.out.println("3. Ver recibo");
                System.out.println("0. Salir");
                opcion = leerEntero(sc, "Opción: ");    // TODO 1

                switch (opcion) {
                    case 1 -> mostrarCatalogo(catalogo);
                    case 2 -> {
                        // Desafío 2: sin do-while; los datos malos los atiende el catch
                        int codigo = leerEntero(sc, "Código (1 a " + catalogo.length
                                + "): ");                  // TODO 1
                        int cantidad = leerEntero(sc, "Cantidad: ");
                        if (n == lineas.length) {
                            System.out.println("El recibo está lleno.");
                        } else {
                            // TODO 2: vender y anotar SOLO si vender no lanzó
                            try {
                                Producto p = catalogo[codigo - 1];   // puede lanzar AIOOBE
                                p.vender(cantidad);                  // puede lanzar las dos
                                lineas[n] = new LineaVenta(p, cantidad);
                                n++;
                                System.out.println("Agregado: " + cantidad
                                        + " x " + p.getNombre());
                            } catch (StockInsuficienteException e) {
                                System.out.println(e.getMessage());
                                System.out.println("→ puede llevar " + e.getDisponible());
                                rechazados++;                         // TODO 4
                            } catch (ArrayIndexOutOfBoundsException
                                    | IllegalArgumentException e) {  // desafío 2: multi-catch
                                System.out.println("Código o cantidad inválidos: "
                                        + e.getMessage());
                                rechazados++;
                            }
                        }
                    }
                    case 3 -> {
                        double subtotal = 0;
                        System.out.println("------------ RECIBO ------------");
                        for (int i = 0; i < n; i++) {
                            LineaVenta lv = lineas[i];
                            Producto p = lv.getProducto();
                            double linea = p.calcularSubtotal(lv.getCantidad()); // cada objeto sabe cobrarse
                            subtotal += linea;
                            System.out.printf(Locale.US, "%-10s %3d x %5.2f %8.2f%n",
                                    p.getNombre(), lv.getCantidad(),
                                    p.getPrecio(), linea);
                        }
                        double porcentaje;
                        if (subtotal >= 100) {
                            porcentaje = 0.10;
                        } else if (subtotal >= 50) {
                            porcentaje = 0.05;
                        } else {
                            porcentaje = 0.0;
                        }
                        double descuento = subtotal * porcentaje;
                        double iva = (subtotal - descuento) * Producto.IVA;
                        double total = subtotal - descuento + iva;
                        System.out.println("--------------------------------");
                        System.out.printf(Locale.US, "%-23s %8.2f%n",
                                "Subtotal", subtotal);
                        System.out.printf(Locale.US, "%-23s %8.2f%n",
                                "Descuento", descuento);
                        System.out.printf(Locale.US, "%-23s %8.2f%n",
                                "IVA 15 %", iva);
                        System.out.printf(Locale.US, "%-23s %8.2f%n",
                                "TOTAL", total);
                        System.out.println("Pedidos rechazados: " + rechazados);
                    }
                    case 0 -> System.out.println("Gracias por su compra.");
                    default -> System.out.println("Opción inválida.");
                }
            } while (opcion != 0);
		}   // TODO 3: aquí se cierra el Scanner (ya no hace falta sc.close())
	}

	private static void mostrarCatalogo(Producto[] catalogo) {
		System.out.printf("%-4s %-10s %7s %8s%n",
		        "Cód", "Producto", "Precio", "Stock");
		for (int i = 0; i < catalogo.length; i++) {
		    System.out.printf(Locale.US, "%-4d %-10s %7.2f %8s%n",
		            i + 1, catalogo[i].getNombre(), catalogo[i].getPrecio(),
		            catalogo[i].getDisponibilidad());   // TODO 2
		}
	}
}
