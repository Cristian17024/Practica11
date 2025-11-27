//package battleship;

public class TableroBattleship {

    private static final int TAM = 10;

    private char[][] propio;
    private char[][] enemigo;

    public TableroBattleship() {
        propio = new char[TAM][TAM];
        enemigo = new char[TAM][TAM];
        inicializar();
    }

    private void inicializar() {
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                propio[i][j] = '~';
                enemigo[i][j] = '?';
            }
        }
    }

    public char[][] getPropio() {
        return propio;
    }

    public char[][] getEnemigo() {
        return enemigo;
    }

    public void mostrarPropio() {
        System.out.println("\n=== TU TABLERO ===");
        mostrar(propio);
    }

    public void mostrarEnemigo() {
        System.out.println("\n=== TABLERO ENEMIGO ===");
        mostrar(enemigo);
    }

    private void mostrar(char[][] t) {
        System.out.print("  ");
        for (int i = 0; i < TAM; i++) System.out.print(i + " ");
        System.out.println();

        for (int i = 0; i < TAM; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < TAM; j++) {
                System.out.print(t[i][j] + " ");
            }
            System.out.println();
        }
    }
}
