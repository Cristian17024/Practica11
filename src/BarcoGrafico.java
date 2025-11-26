//package battleship;

import java.util.ArrayList;
import java.util.List;

public class BarcoGrafico {

    private int fila;
    private int columna;
    private int tamaño;
    private boolean horizontal;
    private List<int[]> posiciones;

    public BarcoGrafico(int fila, int columna, int tamaño, boolean horizontal) {
        this.fila = fila;
        this.columna = columna;
        this.tamaño = tamaño;
        this.horizontal = horizontal;
        this.posiciones = calcularPosiciones();
    }

    /** Calcula qué casillas ocupa el barco */
    private List<int[]> calcularPosiciones() {
        List<int[]> lista = new ArrayList<>();
        for (int i = 0; i < tamaño; i++) {
            if (horizontal) lista.add(new int[]{fila, columna + i});
            else lista.add(new int[]{fila + i, columna});
        }
        return lista;
    }

    public List<int[]> getPosiciones() {
        return posiciones;
    }

    /** Dibuja el barco usando círculos */
    public void dibujar(Canvas canvas) {
        final int TAM_CUADRO = 30;
        final int OFFSET_X = 50;
        final int OFFSET_Y = 50;

        for (int[] pos : posiciones) {
            int f = pos[0];
            int c = pos[1];

            int x = OFFSET_X + c * TAM_CUADRO + TAM_CUADRO / 2;
            int y = OFFSET_Y + f * TAM_CUADRO + TAM_CUADRO / 2;

            Circle circle = new Circle();
            circle.changeColor("green");
            circle.changeSize(22);
            circle.moveHorizontal(x);
            circle.moveVertical(y);
            circle.makeVisible();
        }
    }
}

