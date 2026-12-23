package ec.edu.epn.poo.lab8;

// Lab S8 · Parte III-b: el orden de los catch
public class Orden {
    static String[] catalogo = {"Cuaderno", "Esfero", "Borrador", "Regla", "Carpeta"};

    static void elegir(String texto) {
        try {
            int n = Integer.parseInt(texto);
            System.out.println(catalogo[n]);
        } catch (IllegalArgumentException e) {      // hijo: primero el más específico
            System.out.println("I: " + e.getClass().getSimpleName());
        } catch (RuntimeException e) {              // padre: después el más general
            System.out.println("R: " + e.getClass().getSimpleName());
        }
    }

    public static void main(String[] args) {
        elegir("2");
        elegir("abc");
        elegir("7");
    }
}
