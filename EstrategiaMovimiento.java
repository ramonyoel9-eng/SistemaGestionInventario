/**
 * Contrato comun para las operaciones que modifican las existencias.
 * Patron aplicado: Strategy.
 */
public interface EstrategiaMovimiento {
    int procesar(int existenciaActual, int cantidad);
}
