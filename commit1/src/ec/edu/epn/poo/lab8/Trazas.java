package ec.edu.epn.poo.lab8;

// Lab S8 · Parte II: leer tres stack traces. Cambie el valor de caso (1, 2, 3)
public class Trazas {
    public static void main(String[] args) {
        int caso = 1;
        if (caso == 1) {
            Producto p = new ProductoFisico("Lápiz", -0.30, 20);   // precio inválido
            System.out.println(p);
        } else if (caso == 2) {
            Producto p = null;
            System.out.println(p.getNombre());                     // sin objeto
        } else {
            int[] carrito = new int[5];
            carrito[5] = 2;                                         // índice 5 de 5
        }
        System.out.println("Fin");
    }
}
