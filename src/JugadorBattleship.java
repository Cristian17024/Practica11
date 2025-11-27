import java.io.IOException;
import java.util.Scanner;

public class JugadorBattleship {

    private Scanner scanner;
    private String nombreJugador;
    private BattleshipP2P conexion;
    private JuegoBattleship juego;

    private boolean modoGrafico = false;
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
        elegirModo();
    }

    // ---------------- MODO ----------------
    private void elegirModoGrafico() {
        while (true) {
            System.out.println("\nSelecciona modo:");
            System.out.println("1. Terminal");
            System.out.println("2. Gráfico");
            System.out.print("Opción: ");

            String opcion = scanner.nextLine();

            if ("1".equals(opcion)) {
                modoGrafico = false;
                break;
            } else if ("2".equals(opcion)) {
                modoGrafico = true;
                break;
            } else System.out.println("Opción inválida.");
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
            } else System.out.println("Opción inválida.");
        }
    }

    // ---------------- CONEXIÓN ----------------
    private void esperarConexion() {
        try {
            conexion.esperarConexion();
            conexion.enviarNombre(nombreJugador);
            System.out.println("Conectado contra: " + conexion.recibirNombre());
            iniciarJuego();
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void conectarAPartida() {
        try {
            System.out.print("Ingresa IP del servidor: ");
            conexion.conectar(scanner.nextLine());
            conexion.enviarNombre(nombreJugador);
            System.out.println("Conectado contra: " + conexion.recibirNombre());
            iniciarJuego();
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ---------------- JUEGO ----------------
    private void iniciarJuego() throws IOException {
        System.out.println("\n=== INICIANDO JUEGO ===");

        // Colocar barcos automáticamente
        juego.colocarBarcosAutomaticamente();

        // Inicializar tableros gráficos si corresponde
        if (modoGrafico) {
            tableroPropio = new TableroGrafico();
            tableroEnemigo = new TableroGrafico();
            tableroPropio.mostrarBarcosDesdeMatriz(juego.getTablero().getPropio());
        } else {
            juego.getTablero().mostrarPropio();
        }

        // Sincronización con el oponente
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

    // ---------------- TURNO LOCAL ----------------
    private void turnoLocal() throws IOException {
        System.out.println("\n=== TU TURNO ===");
        if (!modoGrafico) {
            juego.getTablero().mostrarEnemigo();
        }

        int[] disparo = juego.obtenerDisparoJugador();
        conexion.enviarMensaje(ProtocoloBattleship.construirMensajeDisparo(disparo[0], disparo[1]));

        MensajeBattleship msg = ProtocoloBattleship.parsearMensaje(conexion.recibirMensaje());

        switch (msg.comando) {
            case ProtocoloBattleship.IMPACTO, ProtocoloBattleship.HUNDIDO -> {
                System.out.println("IMPACTO!");
                juego.registrarImpacto(disparo[0], disparo[1]);
                if (modoGrafico) tableroEnemigo.dibujarImpacto(disparo[0], disparo[1]);
            }

            case ProtocoloBattleship.FALLO -> {
                System.out.println("FALLO.");
                juego.registrarFallo(disparo[0], disparo[1]);
                if (modoGrafico) tableroEnemigo.dibujarFallo(disparo[0], disparo[1]);
            }

            case ProtocoloBattleship.JUEGO_TERMINADO -> {
                System.out.println("¡GANASTE!");
                System.exit(0);
            }
        }
    }

    // ---------------- TURNO REMOTO ----------------
    private boolean turnoRemoto() throws IOException {
        System.out.println("\n=== TURNO DEL OPONENTE ===");

        MensajeBattleship msg = ProtocoloBattleship.parsearMensaje(conexion.recibirMensaje());
        if (!msg.comando.equals(ProtocoloBattleship.DISPARAR)) return true;

        boolean impacto = juego.recibirDisparo(msg.x, msg.y);
        String tipo = juego.obtenerTipoBarcoEn(msg.x, msg.y);

        if (!impacto) {
            conexion.enviarMensaje(ProtocoloBattleship.construirMensajeResultado(
                    ProtocoloBattleship.FALLO, msg.x, msg.y, null));
            if (modoGrafico) tableroPropio.dibujarFallo(msg.x, msg.y);
            return true;
        }

        boolean hundido = juego.estaBarcoHundido(tipo);

        if (hundido) {
            conexion.enviarMensaje(ProtocoloBattleship.construirMensajeResultado(
                    ProtocoloBattleship.HUNDIDO, msg.x, msg.y, tipo));

            if (modoGrafico) tableroPropio.dibujarImpacto(msg.x, msg.y);

            if (juego.todosBarcosHundidos()) {
                System.out.println("¡PERDISTE!");
                conexion.enviarMensaje(ProtocoloBattleship.JUEGO_TERMINADO);
                return false;
            }
        } else {
            conexion.enviarMensaje(ProtocoloBattleship.construirMensajeResultado(
                    ProtocoloBattleship.IMPACTO, msg.x, msg.y, null));
            if (modoGrafico) tableroPropio.dibujarImpacto(msg.x, msg.y);
        }

        return true;
    }
}
