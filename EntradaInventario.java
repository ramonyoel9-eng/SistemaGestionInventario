/**
 * Estrategia concreta que aumenta las existencias.
 */
public class EntradaInventario implements EstrategiaMovimiento {
    @Override
    public int procesar(int existenciaActual, int cantidad) {
        ValidadorMovimiento.validar(existenciaActual, cantidad, "entrada");
        return existenciaActual + cantidad;
    }
}
