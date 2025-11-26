import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class JuegoBattleshipTest {

    private JuegoBattleship juego;

    @BeforeEach
    void setUp() {
        juego = new JuegoBattleship();
    }

    @Test
    void testColocarBarcosAutomaticamente() {
        juego.colocarBarcosAutomaticamente();
        char[][] tablero = juego.getTablero().getPropio();
        int cuentaBarcos = 0;

        for (int i = 0; i < 10; i++)
            for (int j = 0; j < 10; j++)
                if (tablero[i][j] != '~') cuentaBarcos++;

        // Suma de tamaños de barcos: 5+4+3+3+2 = 17
        assertEquals(17, cuentaBarcos);
    }

    @Test
    void testRecibirDisparoAgua() {
        boolean impacto = juego.recibirDisparo(0,0);
        assertFalse(impacto);
        assertEquals('O', juego.getTablero().getPropio()[0][0]);
    }

    @Test
    void testRecibirDisparoBarco() {
        // Colocamos un barco manual para probar
        juego.getTablero().getPropio()[0][0] = 'P';
        boolean impacto = juego.recibirDisparo(0,0);
        assertTrue(impacto);
        assertEquals('X', juego.getTablero().getPropio()[0][0]);
        assertEquals(1, juego.impactos.get("PORTAAVIONES"));
    }

    @Test
    void testRegistrarImpactoYFallo() {
        juego.registrarImpacto(1,1);
        juego.registrarFallo(2,2);

        assertEquals('X', juego.getTablero().getEnemigo()[1][1]);
        assertEquals('O', juego.getTablero().getEnemigo()[2][2]);
    }

    @Test
    void testEstaBarcoHundido() {
        juego.impactos.put("SUBMARINO", 3); // tamaño del submarino = 3
        assertTrue(juego.estaBarcoHundido("SUBMARINO"));

        juego.impactos.put("DESTRUCTOR", 1); // tamaño del destructor = 2
        assertFalse(juego.estaBarcoHundido("DESTRUCTOR"));
    }

}
