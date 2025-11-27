//package battleship;

public class ProtocoloBattleship {

    public static final String LISTO = "LISTO";
    public static final String DISPARAR = "DISPARAR";
    public static final String IMPACTO = "IMPACTO";
    public static final String FALLO = "FALLO";
    public static final String HUNDIDO = "HUNDIDO";
    public static final String JUEGO_TERMINADO = "JUEGO_TERMINADO";

    public static final String SEP = "|";
    public static final String SEP_COORD = ",";

    public static String construirMensajeDisparo(int x, int y) {
        return DISPARAR + SEP + x + SEP_COORD + y;
    }

    public static String construirMensajeResultado(String r, int x, int y, String barco) {
        return r + SEP + x + SEP_COORD + y + (barco != null ? SEP + barco : "");
    }

    public static MensajeBattleship parsearMensaje(String mensaje) {
        return new MensajeBattleship(mensaje);
    }
}   
