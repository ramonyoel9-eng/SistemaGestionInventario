/**
 * Centraliza las validaciones comunes de los movimientos de inventario.
 */
public final class ValidadorMovimiento {

    private ValidadorMovimiento() {
        // Evita crear instancias de esta clase de utilidad.
    }

    public static void validar(int existenciaActual, int cantidad, String tipoMovimiento) {
        if (existenciaActual < 0) {
            throw new IllegalArgumentException("La existencia actual no puede ser negativa.");
        }
        if (cantidad <= 0) {
            throw new IllegalArgumentException(
                    "La cantidad de " + tipoMovimiento + " debe ser mayor que cero.");
        }
    }
}
