package src.test.java;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TableroBattleshipTest {

    @Test
    public void testGenerarTablero() {
        TableroBattleship tablero = new TableroBattleship(10);

        char[][] matriz = tablero.getTablero();

        assertNotNull(matriz, "El tablero no debe ser nulo");
        assertEquals(10, matriz.length, "El tablero debe tener 10 filas");
        assertEquals(10, matriz[0].length, "El tablero debe tener 10 columnas");

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                assertEquals('~', matriz[i][j], "El tablero debe inicializarse con '~'");
            }
        }
    }
}
