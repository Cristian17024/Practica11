public class TableroGraficoTest {

    public static void main(String[] args) {

        // Crear tablero
        TableroGrafico tablero = new TableroGrafico();

        // Espera 1 segundo para ver la cuadrícula antes de dibujar barcos
        esperar(1000);

        // Crear un barco (fila 2, col 3, tamaño 4, horizontal)
        BarcoGrafico barco = new BarcoGrafico(2, 3, 4, true);
        tablero.dibujarBarco(barco);

        // Espera y dibuja un impacto en una parte del barco
        esperar(1000);
        tablero.dibujarImpacto(2, 4);

        // Espera y dibuja un fallo en el tablero
        esperar(1000);
        tablero.dibujarFallo(5, 7);

        // Espera y dibuja otro barco vertical
        esperar(1000);
        BarcoGrafico barco2 = new BarcoGrafico(6, 1, 3, false);
        tablero.dibujarBarco(barco2);
    }

    /** Método auxiliar para pausas visuales */
    private static void esperar(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {}
    }
}
