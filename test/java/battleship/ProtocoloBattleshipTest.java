package battleship;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProtocoloBattleshipTest {

    @Test
    void generarMensajeDisparo() {
        String msg = ProtocoloBattleship.construirMensajeDisparo(4, 7);
        assertEquals("DISPARAR|4,7", msg);
    }

    @Test
    void parsearMensajeDisparo() {
        ProtocoloBattleship.Mensaje m =
            ProtocoloBattleship.parsearMensaje("DISPARAR|2,5");

        assertEquals("DISPARAR", m.comando);
        assertEquals(2, m.x);
        assertEquals(5, m.y);
    }

    @Test
    void mensajeImpacto() {
        String msg = ProtocoloBattleship.construirMensajeResultado(
                ProtocoloBattleship.IMPACTO, 3, 8, null);

        assertEquals("IMPACTO|3,8", msg);
    }

    @Test
    void parsearHundido() {
        ProtocoloBattleship.Mensaje m =
            ProtocoloBattleship.parsearMensaje("HUNDIDO|5,1|ACORAZADO");

        assertEquals("HUNDIDO", m.comando);
        assertEquals(5, m.x);
        assertEquals(1, m.y);
        assertEquals("ACORAZADO", m.tipoBarco);
    }
}
