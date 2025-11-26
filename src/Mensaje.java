import java.util.HashMap;
import java.util.Map;

public class Mensaje {

    protected String comando;
    protected Map<String, String> parametros = new HashMap<>();

    public Mensaje(String mensaje) {
        String[] partes = mensaje.split("\\|");
        comando = partes[0];

        // Si hay parámetros extra, cada juego decide cómo parsearlos
        if (partes.length > 1) {
            for (int i = 1; i < partes.length; i++) {
                parametros.put("param" + i, partes[i]);
            }
        }
    }

    public String getComando() {
        return comando;
    }

    public String getParametro(String clave) {
        return parametros.get(clave);
    }

    public void setParametro(String clave, String valor) {
        parametros.put(clave, valor);
    }

    public String serializar() {
        StringBuilder sb = new StringBuilder(comando);
        for (String v : parametros.values()) {
            sb.append("|").append(v);
        }
        return sb.toString();
    }
}
