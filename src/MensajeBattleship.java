public class MensajeBattleship extends Mensaje {

    public MensajeBattleship(String mensaje) {
        super(mensaje);

        // Extraer x,y y tipoBarco usando tu formato actual
        if (parametros.containsKey("param1")) {
            String[] coords = parametros.get("param1").split(",");
            x = Integer.parseInt(coords[0]);
            y = Integer.parseInt(coords[1]);
        }

        if (parametros.containsKey("param2")) {
            tipoBarco = parametros.get("param2");
        }
    }

    public int x;
    public int y;
    public String tipoBarco;
}
