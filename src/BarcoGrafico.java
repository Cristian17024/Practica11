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
        posiciones = new ArrayList<>();
        for (int i = 0; i < tamaño; i++) {
            if (horizontal) posiciones.add(new int[]{fila, columna + i});
            else posiciones.add(new int[]{fila + i, columna});
        }
    }

    public void dibujar(Canvas canvas, int offsetX, int offsetY, int tamCuadro) {
        for (int[] pos : posiciones) {
            int f = pos[0];
            int c = pos[1];

            Circle circle = new Circle();
            circle.changeColor("green");
            circle.changeSize(tamCuadro - 10); // deja margen dentro del cuadro
            circle.setXPosition(offsetX + c * tamCuadro + 5);
            circle.setYPosition(offsetY + f * tamCuadro + 5);
            circle.makeVisible();
        }
    }
}
