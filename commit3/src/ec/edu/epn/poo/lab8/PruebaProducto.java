package ec.edu.epn.poo.lab8;

// Lab S8 · Parte V: las pruebas ahora esperan excepciones
public class PruebaProducto {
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
        ProductoFisico c = new ProductoFisico("Cuaderno", 2.50, 10);

        // Casos 1 y 2: una venta válida no lanza nada
        boolean lanzo = false;
        try {
            c.vender(3);
        } catch (StockInsuficienteException e) {
            lanzo = true;
        }
        verificar("1. vender(3) no lanza excepción", !lanzo);
        verificar("2. el stock baja a 7", c.getStock() == 7);

        // Casos 3 a 6: sin stock suficiente, la excepción trae los datos
        StockInsuficienteException capturada = null;
        try {
            c.vender(99);
        } catch (StockInsuficienteException e) {
            capturada = e;
        }
        verificar("3. vender(99) lanza StockInsuficienteException",
                capturada != null);
        verificar("4. un pedido rechazado no cambia el stock",
                c.getStock() == 7);
        verificar("5. la excepción trae solicitado 99 y disponible 7",
                capturada != null && capturada.getSolicitado() == 99
                && capturada.getDisponible() == 7);
        verificar("6. getMessage() trae el mensaje completo",
                capturada != null && "Stock insuficiente de Cuaderno: pidió 99, hay 7"
                        .equals(capturada.getMessage()));

        // Casos 7 y 8: cantidad 0 o negativa es un error de programación
        boolean lanzoCero = false;
        try {
            c.vender(0);
        } catch (IllegalArgumentException e) {
            lanzoCero = true;
        } catch (StockInsuficienteException e) {
            // no debería llegar aquí
        }
        verificar("7. vender(0) lanza IllegalArgumentException", lanzoCero);

        boolean lanzoNegativo = false;
        try {
            c.vender(-2);
        } catch (IllegalArgumentException e) {
            lanzoNegativo = true;
        } catch (StockInsuficienteException e) {
            // no debería llegar aquí
        }
        verificar("8. vender(-2) lanza IllegalArgumentException", lanzoNegativo);

        // Casos 9 y 10: setPrecio sigue igual que en el Lab S7
        verificar("9. setPrecio(-1) devuelve false", !c.setPrecio(-1));
        verificar("10. el precio sigue en 2.50", c.getPrecio() == 2.50);

        // Casos 11 y 12: la regla nace sin stock y no se puede vender
        ProductoFisico r = new ProductoFisico("Regla", 1.20);
        verificar("11. la regla está agotada", r.isAgotado());
        boolean lanzoRegla = false;
        try {
            r.vender(1);
        } catch (StockInsuficienteException e) {
            lanzoRegla = e.getDisponible() == 0;
        }
        verificar("12. vender(1) de la regla lanza (disponible 0)", lanzoRegla);

        // Desafío 1 · casos 13 y 14: reponer() también avisa
        boolean lanzoReponer = false;
        try {
            c.reponer(0);
        } catch (IllegalArgumentException e) {
            lanzoReponer = true;
        }
        verificar("13. reponer(0) lanza IllegalArgumentException", lanzoReponer);
        c.reponer(5);
        verificar("14. reponer(5) sube el stock de 7 a 12", c.getStock() == 12);

        System.out.printf("%n%d OK · %d FALLA%n", ok, fallas);
    }
}
