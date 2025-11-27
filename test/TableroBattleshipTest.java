import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TableroBattleshipTest {

    private TableroBattleship tablero;

    @BeforeEach
    void setUp() {
        tablero = new TableroBattleship();
    }

    @Test
    void testTableroPropioInicializado() {
        char[][] propio = tablero.getPropio();
        assertNotNull(propio);
        assertEquals(10, propio.length);
        assertEquals(10, propio[0].length);
    }

    @Test
    void testTableroEnemigoInicializado() {
        char[][] enemigo = tablero.getEnemigo();
        assertNotNull(enemigo);
        assertEquals(10, enemigo.length);
        assertEquals(10, enemigo[0].length);
    }

    @Test
    void testCaracteresInicialesPropio() {
        char[][] propio = tablero.getPropio();
        for (int i = 0; i < propio.length; i++) {
            for (int j = 0; j < propio[i].length; j++) {
                assertEquals('~', propio[i][j]);
            }
        }
    }

    @Test
    void testCaracteresInicialesEnemigo() {
        char[][] enemigo = tablero.getEnemigo();
        for (int i = 0; i < enemigo.length; i++) {
            for (int j = 0; j < enemigo[i].length; j++) {
                assertEquals('?', enemigo[i][j]);
            }
        }
    }

    @Test
    void testMostrarNoLanzaExcepcion() {
        assertDoesNotThrow(() -> tablero.mostrarPropio());
        assertDoesNotThrow(() -> tablero.mostrarEnemigo());
    }
}
