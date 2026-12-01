/**
 * Estrategia concreta que disminuye las existencias.
 */
public class SalidaInventario implements EstrategiaMovimiento {
    @Override
    public int procesar(int existenciaActual, int cantidad) {
        ValidadorMovimiento.validar(existenciaActual, cantidad, "salida");

        if (cantidad > existenciaActual) {
            throw new IllegalArgumentException("No hay existencias suficientes para realizar la salida.");
        }
        return existenciaActual - cantidad;
    }
}
