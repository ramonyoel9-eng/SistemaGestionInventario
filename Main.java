/**
 * Demostracion de las tres estrategias y de una validacion.
 */
public class Main {
    public static void main(String[] args) {
        GestorInventario gestor = new GestorInventario();
        int existencia = 10;

        gestor.setEstrategia(new EntradaInventario());
        existencia = gestor.procesarMovimiento(existencia, 5);
        System.out.println("Entrada de 5 unidades: " + existencia);

        gestor.setEstrategia(new SalidaInventario());
        existencia = gestor.procesarMovimiento(existencia, 4);
        System.out.println("Salida de 4 unidades: " + existencia);

        gestor.setEstrategia(new AjusteInventario());
        existencia = gestor.procesarMovimiento(existencia, 20);
        System.out.println("Ajuste a 20 unidades: " + existencia);

        try {
            gestor.setEstrategia(new SalidaInventario());
            existencia = gestor.procesarMovimiento(existencia, 25);
        } catch (IllegalArgumentException error) {
            System.out.println("Validacion de salida: " + error.getMessage());
        }
    }
}
