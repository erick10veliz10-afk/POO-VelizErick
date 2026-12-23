package ec.edu.epn.poo.lab8;

import java.util.InputMismatchException;
import java.util.Scanner;

// Lab S8 · Parte III-a: leer un entero sin hasNextInt()
public class Entrada {
    static int leerEntero(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return sc.nextInt();                    // camino normal
            } catch (InputMismatchException e) {        // camino excepcional
                System.out.println("No es un entero.");
                sc.next();                              // descarta lo que no sirve
            } finally {
                System.out.println("  (intento terminado)");
            }
        }
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {     // se cierra solo
            int cantidad = leerEntero(sc, "Cantidad: ");
            System.out.println("Leído: " + cantidad);
        }
    }
}
