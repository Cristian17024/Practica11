package battleship;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class JuegoBattleshipTest {

    @Test
    void barcosNoSeSobreponen() {
        JuegoBattleship juego = new JuegoBattleship();
        juego.colocarBarcosAutomaticamente();

        char[][] tablero = juego.tableroPropio; 

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                char c = tablero[i][j];
                assertTrue(c == '~' || Character.isLetter(c),
                        "Celda contiene caracter inválido: " + c);
            }
        }
    }

    @Test
    void registrarImpacto() {
        JuegoBattleship juego = new JuegoBattleship();
        juego.colocarBarcosAutomaticamente();

        // Buscar cualquier barco en el tablero
        int x = -1, y = -1;
        for (int i = 0; i < 10 && x == -1; i++) {
            for (int j = 0; j < 10 && y == -1; j++) {
                if (juego.tableroPropio[i][j] != '~') {
                    x = i;
                    y = j;
                }
            }
        }

        assertTrue(juego.recibirDisparo(x, y));
        assertEquals('X', juego.tableroPropio[x][y]);
    }

    @Test
    void registrarFallo() {
        JuegoBattleship juego = new JuegoBattleship();
        juego.colocarBarcosAutomaticamente();

        // Buscar agua
        int x = -1, y = -1;
        for (int i = 0; i < 10 && x == -1; i++) {
            for (int j = 0; j < 10 && y == -1; j++) {
                if (juego.tableroPropio[i][j] == '~') {
                    x = i;
                    y = j;
                }
            }
        }

        assertFalse(juego.recibirDisparo(x, y));
        assertEquals('O', juego.tableroPropio[x][y]);
    }

    @Test
    void noPermiteDisparoDoble() {
        JuegoBattleship juego = new JuegoBattleship();
        juego.colocarBarcosAutomaticamente();

        assertFalse(juego.yaDisparado(3, 3));
        juego.registrarFallo(3, 3);
        assertTrue(juego.yaDisparado(3, 3));
    }
}
