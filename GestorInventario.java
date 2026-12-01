/**
 * Contexto del patron Strategy: delega el procesamiento
 * en la estrategia que se encuentre seleccionada.
 */
public class GestorInventario {
    private EstrategiaMovimiento estrategia;

    public void setEstrategia(EstrategiaMovimiento estrategia) {
        if (estrategia == null) {
            throw new IllegalArgumentException("Debe seleccionar una estrategia.");
        }
        this.estrategia = estrategia;
    }

    public int procesarMovimiento(int existenciaActual, int cantidad) {
        if (estrategia == null) {
            throw new IllegalStateException("No se ha seleccionado una estrategia.");
        }
        return estrategia.procesar(existenciaActual, cantidad);
    }
}
