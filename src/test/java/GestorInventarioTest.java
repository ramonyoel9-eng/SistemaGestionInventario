import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GestorInventarioTest {

    @Test
    void probarEntradaInventario() {
        GestorInventario gestor = new GestorInventario();
        gestor.setEstrategia(new EntradaInventario());

        assertEquals(15, gestor.procesarMovimiento(10, 5));
    }

    @Test
    void probarSalidaInventario() {
        GestorInventario gestor = new GestorInventario();
        gestor.setEstrategia(new SalidaInventario());

        assertEquals(6, gestor.procesarMovimiento(10, 4));
    }

    @Test
    void probarAjusteInventario() {
        GestorInventario gestor = new GestorInventario();
        gestor.setEstrategia(new AjusteInventario());

        assertEquals(20, gestor.procesarMovimiento(10, 20));
    }

    @Test
    void probarSalidaMayorQueExistencia() {
        GestorInventario gestor = new GestorInventario();
        gestor.setEstrategia(new SalidaInventario());

        assertThrows(IllegalArgumentException.class,
                () -> gestor.procesarMovimiento(10, 15));
    }

    @Test
    void probarGestorSinEstrategia() {
        GestorInventario gestor = new GestorInventario();

        assertThrows(IllegalStateException.class,
                () -> gestor.procesarMovimiento(10, 5));
    }
    @Test
    void probarEntradaConExistenciaNegativa() {
        EntradaInventario entrada = new EntradaInventario();

        assertThrows(IllegalArgumentException.class,
                () -> entrada.procesar(-1, 5));
    }

    @Test
    void probarEntradaConCantidadCero() {
        EntradaInventario entrada = new EntradaInventario();

        assertThrows(IllegalArgumentException.class,
                () -> entrada.procesar(10, 0));
    }

    @Test
    void probarSalidaConExistenciaNegativa() {
        SalidaInventario salida = new SalidaInventario();

        assertThrows(IllegalArgumentException.class,
                () -> salida.procesar(-1, 5));
    }

    @Test
    void probarSalidaConCantidadCero() {
        SalidaInventario salida = new SalidaInventario();

        assertThrows(IllegalArgumentException.class,
                () -> salida.procesar(10, 0));
    }

}
