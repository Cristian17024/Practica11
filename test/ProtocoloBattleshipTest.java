import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProtocoloBattleshipTest {

    @Test
    void testConstruirMensajeDisparo() {
        String msg = ProtocoloBattleship.construirMensajeDisparo(2, 3);
        assertEquals("DISPARAR|2,3", msg);
    }

    @Test
    void testConstruirMensajeResultadoConBarco() {
        String msg = ProtocoloBattleship.construirMensajeResultado(
                ProtocoloBattleship.HUNDIDO, 1, 4, "Portaaviones");
        assertEquals("HUNDIDO|1,4|Portaaviones", msg);
    }

    @Test
    void testConstruirMensajeResultadoSinBarco() {
        String msg = ProtocoloBattleship.construirMensajeResultado(
                ProtocoloBattleship.IMPACTO, 0, 0, null);
        assertEquals("IMPACTO|0,0", msg);
    }

    @Test
    void testParsearMensajeDisparo() {
        String mensaje = "DISPARAR|2,3";
        MensajeBattleship m = ProtocoloBattleship.parsearMensaje(mensaje);
        assertEquals("DISPARAR", m.comando);
        assertEquals(2, m.x);
        assertEquals(3, m.y);
    }

    @Test
    void testParsearMensajeImpacto() {
        String mensaje = "IMPACTO|1,4";
        MensajeBattleship m = ProtocoloBattleship.parsearMensaje(mensaje);
        assertEquals("IMPACTO", m.comando);
        assertEquals(1, m.x);
        assertEquals(4, m.y);
    }
}
