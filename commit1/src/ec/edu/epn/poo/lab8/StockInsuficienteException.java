package ec.edu.epn.poo.lab8;

// Lab S8 · Parte IV: excepción propia. Hereda de Exception: es verificada,
// el compilador obliga a atraparla o a declararla
public class StockInsuficienteException extends Exception {
    private final int solicitado;
    private final int disponible;

    public StockInsuficienteException(String nombre, int solicitado,
            int disponible) {
        super("Stock insuficiente de " + nombre + ": pidió " + solicitado
                + ", hay " + disponible);          // Exception(String message)
        this.solicitado = solicitado;
        this.disponible = disponible;
    }

    public int getSolicitado() {
        return solicitado;
    }

    public int getDisponible() {
        return disponible;
    }
}
