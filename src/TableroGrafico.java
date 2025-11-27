public class TableroGrafico {

    private static final int FILAS = 10;
    private static final int COLUMNAS = 10;
    private static final int TAM_CUADRO = 50;  // tamaño de cada cuadro
    private static final int OFFSET_X = 50;    // margen izquierda
    private static final int OFFSET_Y = 50;    // margen arriba

    private Canvas canvas;
    private Square[][] cuadricula;

    public TableroGrafico() {
        canvas = Canvas.getCanvas();
        canvas.setVisible(true);
        cuadricula = new Square[FILAS][COLUMNAS];

        dibujarCuadricula();
    }

    private void dibujarCuadricula() {
        for (int f = 0; f < FILAS; f++) {
            for (int c = 0; c < COLUMNAS; c++) {
                Square sq = new Square();
                sq.changeColor("black");  // color del contorno
                sq.changeSize(TAM_CUADRO);
                sq.setXPosition(OFFSET_X + c * TAM_CUADRO);
                sq.setYPosition(OFFSET_Y + f * TAM_CUADRO);
                sq.makeVisible();
                cuadricula[f][c] = sq;
            }
        }
    }

    public void dibujarBarco(BarcoGrafico barco) {
        barco.dibujar(canvas, OFFSET_X, OFFSET_Y, TAM_CUADRO);
    }

    public void dibujarImpacto(int fila, int col) {
        Circle c = new Circle();
        c.changeColor("red");
        c.changeSize(30);
        c.setXPosition(OFFSET_X + col * TAM_CUADRO + 10);
        c.setYPosition(OFFSET_Y + fila * TAM_CUADRO + 10);
        c.makeVisible();
    }

    public void dibujarFallo(int fila, int col) {
        Circle c = new Circle();
        c.changeColor("gray");
        c.changeSize(30);
        c.setXPosition(OFFSET_X + col * TAM_CUADRO + 10);
        c.setYPosition(OFFSET_Y + fila * TAM_CUADRO + 10);
        c.makeVisible();
    }

    public void mostrarBarcosDesdeMatriz(char[][] propio) {
        if (propio == null) return;
        for (int f = 0; f < FILAS; f++) {
            for (int c = 0; c < COLUMNAS; c++) {
                if (propio[f][c] != '~') {
                    Circle circle = new Circle();
                    circle.changeColor("green");
                    circle.changeSize(40);
                    circle.setXPosition(OFFSET_X + c * TAM_CUADRO + 5);
                    circle.setYPosition(OFFSET_Y + f * TAM_CUADRO + 5);
                    circle.makeVisible();
                }
            }
        }
    }
}
