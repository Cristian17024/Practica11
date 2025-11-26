import java.io.IOException;
import java.util.Scanner;

public class JugadorBattleship {

    private Scanner scanner;
    private String nombreJugador;
    private BattleshipP2P conexion;
    private JuegoBattleship juego;

    // NUEVO: modo gráfico
    private boolean modoGrafico = false;

    // NUEVO: tableros gráficos
    private TableroGrafico tableroPropio;
    private TableroGrafico tableroEnemigo;

    public JugadorBattleship() {
        scanner = new Scanner(System.in);
        juego = new JuegoBattleship();
    }

    public void iniciar() {
        System.out.println("=== BATTLESHIP P2P ===");
        System.out.print("Ingresa tu nombre: ");
        nombreJugador = scanner.nextLine();

        elegirModoGrafico();
        elegirModo(); // Crear o unirse a partida
    }

    private void elegirModoGrafico() {
        while (true) {
            System.out.println("\nSelecciona modo:");
            System.out.println("1. Terminal");
            System.out.println("2. Gráfico");
            System.out.print("Opción: ");

            String opcion = scanner.nextLine();

            if ("1".equals(opcion)) {
                modoGrafico = false;
                System.out.println("Modo terminal activado.");
                break;

            } else if ("2".equals(opcion)) {
                modoGrafico = true;
                System.out.println("Modo gráfico activado.");
                break;

            } else {
                System.out.println("Opción inválida.");
            }
        }
    }

    private void elegirModo() {
        while (true) {
            System.out.println("\nSelecciona modo:");
            System.out.println("1. Crear partida");
            System.out.println("2. Unirse a partida");
            System.out.print("Opción: ");

            String opcion = scanner.nextLine();

            if ("1".equals(opcion)) {
                conexion = new BattleshipP2P(true);
                esperarConexion();
                break;

            } else if ("2".equals(opcion)) {
                conexion = new BattleshipP2P(false);
                conectarAPartida();
                break;

            } else {
                System.out.println("Opción inválida.");
            }
        }
    }

    private void esperarConexion() {
        try {
            conexion.esperarConexion();
            conexion.enviarNombre(nombreJugador);
            String nombreOponente = conexion.recibirNombre();
            System.out.println("Conectado con: " + nombreOponente);
            iniciarJuego();

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void conectarAPartida() {
        try {
            System.out.print("Ingresa IP del servidor: ");
            String ip = scanner.nextLine();

            conexion.conectar(ip);
            conexion.enviarNombre(nombreJugador);
            String nombreOponente = conexion.recibirNombre();
            System.out.println("Conectado con: " + nombreOponente);
            iniciarJuego();

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void iniciarJuego() throws IOException {
        System.out.println("\n=== INICIANDO JUEGO ===");

        // Colocar barcos automáticamente
        juego.colocarBarcosAutomaticamente();

        // INICIALIZACIÓN DE TABLEROS GRÁFICOS
        if (modoGrafico) {
            tableroPropio = new TableroGrafico();
            tableroEnemigo = new TableroGrafico();

            dibujarBarcosGraficos();
        } else {
            System.out.println("Tus barcos:");
            juego.getTablero().mostrarPropio();
        }

        // Enviar “listo”
        conexion.enviarMensaje(ProtocoloBattleship.LISTO);
        conexion.recibirMensaje();

        boolean miTurno = conexion.esServidor();

        while (true) {
            if (miTurno) {
                turnoLocal();
                miTurno = false;
            } else {
                if (!turnoRemoto()) break;
                miTurno = true;
            }
        }
    }

    // NUEVO: dibuja los barcos en el tablero gráfico
    /** Dibuja los barcos desde la matriz char[][] del TableroBattleship */
    private void dibujarBarcosGraficos() {
        if (juego == null) return;

        char[][] propio = juego.getTablero().getPropio();

        if (tableroPropio != null) {
            tableroPropio.mostrarBarcosDesdeMatriz(propio);
        }
    }


    private void turnoLocal() throws IOException {
        System.out.println("\n=== TU TURNO ===");

        if (!modoGrafico) {
            juego.getTablero().mostrarEnemigo();
        }

        int[] disparo = juego.obtenerDisparoJugador();
        conexion.enviarMensaje(ProtocoloBattleship.construirMensajeDisparo(disparo[0], disparo[1]));

        String respuesta = conexion.recibirMensaje();
        MensajeBattleship msg = ProtocoloBattleship.parsearMensaje(respuesta);

        switch (msg.comando) {
            case ProtocoloBattleship.IMPACTO:
                System.out.println("IMPACTO!");
                juego.registrarImpacto(disparo[0], disparo[1]);

                if (modoGrafico)
                    tableroEnemigo.dibujarImpacto(disparo[0], disparo[1]);
                break;

            case ProtocoloBattleship.FALLO:
                System.out.println("FALLO.");
                juego.registrarFallo(disparo[0], disparo[1]);

                if (modoGrafico)
                    tableroEnemigo.dibujarFallo(disparo[0], disparo[1]);
                break;

            case ProtocoloBattleship.HUNDIDO:
                System.out.println("¡HUNDIDO!");
                juego.registrarImpacto(disparo[0], disparo[1]);

                if (modoGrafico)
                    tableroEnemigo.dibujarImpacto(disparo[0], disparo[1]);
                break;

            case ProtocoloBattleship.JUEGO_TERMINADO:
                System.out.println("¡GANASTE!");
                System.exit(0);
        }
    }

    private boolean turnoRemoto() throws IOException {
        System.out.println("\n=== TURNO DEL OPONENTE ===");

        String mensaje = conexion.recibirMensaje();
        MensajeBattleship msg = ProtocoloBattleship.parsearMensaje(mensaje);

        if (!msg.comando.equals(ProtocoloBattleship.DISPARAR)) {
            System.out.println("Mensaje inesperado.");
            return false;
        }

        boolean impacto = juego.recibirDisparo(msg.x, msg.y);

        if (!impacto) {
            conexion.enviarMensaje(ProtocoloBattleship.construirMensajeResultado(
                    ProtocoloBattleship.FALLO, msg.x, msg.y, null));

            if (modoGrafico)
                tableroPropio.dibujarFallo(msg.x, msg.y);

            return true;
        }

        String tipo = juego.obtenerTipoBarcoEn(msg.x, msg.y);
        boolean hundido = juego.estaBarcoHundido(tipo);

        if (modoGrafico)
            tableroPropio.dibujarImpacto(msg.x, msg.y);

        if (hundido) {
            conexion.enviarMensaje(ProtocoloBattleship.construirMensajeResultado(
                    ProtocoloBattleship.HUNDIDO, msg.x, msg.y, tipo));

            if (juego.todosBarcosHundidos()) {
                conexion.enviarMensaje(ProtocoloBattleship.JUEGO_TERMINADO);
                System.out.println("¡PERDISTE!");
                return false;
            }

        } else {
            conexion.enviarMensaje(ProtocoloBattleship.construirMensajeResultado(
                    ProtocoloBattleship.IMPACTO, msg.x, msg.y, null));
        }

        return true;
    }
}
