//package battleship;
//import java.util.List;
import java.util.List;

public class TableroGrafico {

    private static final int TAM_CUADRO = 30;
    private static final int OFFSET_X = 50;
    private static final int OFFSET_Y = 50;

    private Canvas canvas;
    private Square[][] cuadricula;
    private int[][] matrizLogica; // 0 = vacío, 1 = barco, 2 = impacto, 3 = fallo

    private int filas = 10;
    private int columnas = 10;

    public TableroGrafico() {
        this.canvas = Canvas.getCanvas();
        this.cuadricula = new Square[filas][columnas];
        this.matrizLogica = new int[filas][columnas];

        dibujarCuadricula();
    }

    /** Dibuja la cuadricula del tablero */
    private void dibujarCuadricula() {
        for (int fila = 0; fila < filas; fila++) {
            for (int col = 0; col < columnas; col++) {
                Square sq = new Square();
                sq.changeColor("lightblue");
                sq.changeSize(TAM_CUADRO);
                sq.moveHorizontal(OFFSET_X + col * TAM_CUADRO);
                sq.moveVertical(OFFSET_Y + fila * TAM_CUADRO);
                sq.makeVisible();

                cuadricula[fila][col] = sq;
            }
        }
    }

    /** Dibuja un barco gráfico individual */
    public void dibujarBarco(BarcoGrafico barco) {
        barco.dibujar(canvas);
        for (int[] pos : barco.getPosiciones()) {
            matrizLogica[pos[0]][pos[1]] = 1;
        }
    }

    /** Dibuja un impacto (rojo) */
    public void dibujarImpacto(int fila, int col) {
        int x = OFFSET_X + col * TAM_CUADRO + TAM_CUADRO / 2;
        int y = OFFSET_Y + fila * TAM_CUADRO + TAM_CUADRO / 2;

        Circle circle = new Circle();
        circle.changeColor("red");
        circle.changeSize(20);
        circle.moveHorizontal(x);
        circle.moveVertical(y);
        circle.makeVisible();

        matrizLogica[fila][col] = 2;
    }

    /** Dibuja un fallo (gris) */
    public void dibujarFallo(int fila, int col) {
        int x = OFFSET_X + col * TAM_CUADRO + TAM_CUADRO / 2;
        int y = OFFSET_Y + fila * TAM_CUADRO + TAM_CUADRO / 2;

        Circle circle = new Circle();
        circle.changeColor("gray");
        circle.changeSize(20);
        circle.moveHorizontal(x);
        circle.moveVertical(y);
        circle.makeVisible();

        matrizLogica[fila][col] = 3;
    }

    /** NUEVO: Dibuja barcos leyendo el char[][] del TableroBattleship */
    public void mostrarBarcosDesdeMatriz(char[][] propio) {
        if (propio == null) return;

        for (int f = 0; f < Math.min(filas, propio.length); f++) {
            for (int c = 0; c < Math.min(columnas, propio[f].length); c++) {
                if (propio[f][c] != '~') {  // Hay barco

                    int x = OFFSET_X + c * TAM_CUADRO + TAM_CUADRO / 2;
                    int y = OFFSET_Y + f * TAM_CUADRO + TAM_CUADRO / 2;

                    Circle circle = new Circle();
                    circle.changeColor("green");
                    circle.changeSize(22);
                    circle.moveHorizontal(x);
                    circle.moveVertical(y);
                    circle.makeVisible();

                    matrizLogica[f][c] = 1;
                }
            }
        }
    }

    /** Actualiza impactos o fallos desde la lógica */
    public void actualizarDesdeLogica(int[][] matriz) {
        this.matrizLogica = matriz;

        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                if (matriz[f][c] == 2) dibujarImpacto(f, c);
                if (matriz[f][c] == 3) dibujarFallo(f, c);
            }
        }
    }
}
