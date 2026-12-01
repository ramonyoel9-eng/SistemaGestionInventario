/**
 * Estrategia concreta que establece una nueva cantidad de existencias.
 * En esta operacion, 'cantidad' representa el nuevo total deseado.
 */
public class AjusteInventario implements EstrategiaMovimiento {
    @Override
    public int procesar(int existenciaActual, int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException("La nueva existencia no puede ser negativa.");
        }
        return cantidad;
    }
}
