//package battleship;

public class MensajeBattleship {

    public String comando;
    public int x;
    public int y;
    public String tipoBarco;

    public MensajeBattleship(String mensaje) {
        String[] partes = mensaje.split("\\|");
        comando = partes[0];

        if (partes.length > 1) {
            String[] coords = partes[1].split(",");
            x = Integer.parseInt(coords[0]);
            y = Integer.parseInt(coords[1]);
        }

        if (partes.length > 2) {
            tipoBarco = partes[2];
        }
    }
}
