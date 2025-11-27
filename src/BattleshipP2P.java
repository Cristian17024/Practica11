//package battleship;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class BattleshipP2P {

    private static final int PUERTO = 12345;

    private boolean esServidor;
    private ServerSocket serverSocket;
    private Socket socket;
    private PrintWriter salida;
    private BufferedReader entrada;

    public BattleshipP2P(boolean esServidor) {
        this.esServidor = esServidor;
    }

    public boolean esServidor() {

        return esServidor;
    }

    public void esperarConexion() throws IOException {
        serverSocket = new ServerSocket(PUERTO);
        socket = serverSocket.accept();
        configurarFlujos();
    }

    public void conectar(String ip) throws IOException {
        socket = new Socket(ip, PUERTO);
        configurarFlujos();
    }

    private void configurarFlujos() throws IOException {
        salida = new PrintWriter(socket.getOutputStream(), true);
        entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
    }

    public void enviarNombre(String nombre) {
        salida.println(nombre);
    }

    public String recibirNombre() throws IOException {
        return entrada.readLine();
    }

    public void enviarMensaje(String msg) {
        salida.println(msg);
    }

    public String recibirMensaje() throws IOException {
        return entrada.readLine();
    }
}
