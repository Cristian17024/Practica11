import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

public class BarcoGraficoTest {

    @Test
    void testCalcularPosicionesHorizontal() {
        BarcoGrafico barco = new BarcoGrafico(2, 3, 4, true); // horizontal
        List<int[]> posiciones = barco.getPosiciones();

        assertEquals(4, posiciones.size());
        assertArrayEquals(new int[]{2, 3}, posiciones.get(0));
        assertArrayEquals(new int[]{2, 4}, posiciones.get(1));
        assertArrayEquals(new int[]{2, 5}, posiciones.get(2));
        assertArrayEquals(new int[]{2, 6}, posiciones.get(3));
    }

    @Test
    void testCalcularPosicionesVertical() {
        BarcoGrafico barco = new BarcoGrafico(1, 2, 3, false); // vertical
        List<int[]> posiciones = barco.getPosiciones();

        assertEquals(3, posiciones.size());
        assertArrayEquals(new int[]{1, 2}, posiciones.get(0));
        assertArrayEquals(new int[]{2, 2}, posiciones.get(1));
        assertArrayEquals(new int[]{3, 2}, posiciones.get(2));
    }

    
}
