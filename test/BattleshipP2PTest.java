import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class BattleshipP2PTest {

    @Test
    void testConstructorYEsServidor() {
        BattleshipP2P server = new BattleshipP2P(true);
        BattleshipP2P cliente = new BattleshipP2P(false);

        assertTrue(server.esServidor());
        assertFalse(cliente.esServidor());
    }

    @Test
    void testConexionServidorCliente() throws Exception {
        BattleshipP2P server = new BattleshipP2P(true);
        BattleshipP2P cliente = new BattleshipP2P(false);

        Thread hiloServidor = new Thread(() -> {
            try {
                server.esperarConexion();
            } catch (IOException e) {
                fail("Error en el servidor: " + e.getMessage());
            }
        });
        hiloServidor.start();

        Thread.sleep(100); // pequeño delay para asegurar que el servidor esté escuchando
        cliente.conectar("localhost");

        assertNotNull(server);
        assertNotNull(cliente);

        hiloServidor.join();
    }
}
