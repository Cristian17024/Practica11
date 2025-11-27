import java.util.*;

public class JuegoBattleship {

    private TableroBattleship tablero;
    private Map<String, Integer> barcos;
    public Map<String, Integer> impactos;
    private Set<String> disparados;

    public JuegoBattleship() {
        tablero = new TableroBattleship();

        barcos = new HashMap<>();
        barcos.put("PORTAAVIONES", 5);
        barcos.put("ACORAZADO", 4);
        barcos.put("CRUCERO", 3);
        barcos.put("SUBMARINO", 3);
        barcos.put("DESTRUCTOR", 2);

        impactos = new HashMap<>();
        for (String b : barcos.keySet()) impactos.put(b, 0);

        disparados = new HashSet<>();
    }

    public TableroBattleship getTablero() {
        return tablero;
    }

    /* ---------------- BARCO PLACEMENT ---------------- */

    public void colocarBarcosAutomaticamente() {
        Random r = new Random();
        for (var b : barcos.entrySet()) {
            String nombre = b.getKey();
            int tam = b.getValue();
            boolean colocado = false;

            while (!colocado) {
                boolean h = r.nextBoolean();
                int f = r.nextInt(10);
                int c = r.nextInt(10);

                if (puedeColocar(f, c, tam, h)) {
                    colocar(f, c, tam, h, nombre.charAt(0));
                    colocado = true;
                }
            }
        }
    }

    private boolean puedeColocar(int f, int c, int t, boolean h) {
        char[][] p = tablero.getPropio();
        if (h) {
            if (c + t > 10) return false;
            for (int i = c; i < c + t; i++)
                if (p[f][i] != '~') return false;
        } else {
            if (f + t > 10) return false;
            for (int i = f; i < f + t; i++)
                if (p[i][c] != '~') return false;
        }
        return true;
    }

    private void colocar(int f, int c, int t, boolean h, char s) {
        char[][] p = tablero.getPropio();
        if (h) for (int i = c; i < c + t; i++) p[f][i] = s;
        else for (int i = f; i < f + t; i++) p[i][c] = s;
    }

    /* ---------------- DISPAROS ---------------- */

    public boolean recibirDisparo(int f, int c) {
        char[][] p = tablero.getPropio();
        char ch = p[f][c];

        // Agua
        if (ch == '~') {
            p[f][c] = 'O';
            return false;
        }

        // Ya disparado
        if (ch == 'X' || ch == 'O') return false;

        // Barco
        String tipo = obtenerTipoBarcoDesdeChar(ch);
        if (tipo == null) return false; // evita NPE

        impactos.put(tipo, impactos.getOrDefault(tipo, 0) + 1);
        p[f][c] = 'X';
        return true;
    }

    public void registrarImpacto(int f, int c) {
        tablero.getEnemigo()[f][c] = 'X';
        disparados.add(f + "," + c);
    }

    public void registrarFallo(int f, int c) {
        tablero.getEnemigo()[f][c] = 'O';
        disparados.add(f + "," + c);
    }

    public boolean estaBarcoHundido(String tipo) {
        if (tipo == null) return false;
        if (!impactos.containsKey(tipo)) return false;
        return impactos.get(tipo) >= barcos.get(tipo);
    }

    public boolean todosBarcosHundidos() {
        for (String b : barcos.keySet())
            if (!estaBarcoHundido(b)) return false;
        return true;
    }

    public String obtenerTipoBarcoEn(int f, int c) {
        char ch = tablero.getPropio()[f][c];
        return obtenerTipoBarcoDesdeChar(ch);
    }

    private String obtenerTipoBarcoDesdeChar(char c) {
        switch (c) {
            case 'P': return "PORTAAVIONES";
            case 'A': return "ACORAZADO";
            case 'C': return "CRUCERO";
            case 'S': return "SUBMARINO";
            case 'D': return "DESTRUCTOR";
            default: return null;
        }
    }

    public int[] obtenerDisparoJugador() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("Ingresa coordenadas (fila,columna): ");
            String s = sc.nextLine();

            if (!s.contains(",")) continue;
            String[] p = s.split(",");

            int f = Integer.parseInt(p[0].trim());
            int c = Integer.parseInt(p[1].trim());

            if (f >= 0 && f < 10 && c >= 0 && c < 10) {
                if (!disparados.contains(f + "," + c))
                    return new int[]{f, c};
            }
        }
    }
}
