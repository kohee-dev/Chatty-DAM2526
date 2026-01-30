package ChattyCoreeccion;

import java.io.*;
import java.net.Socket;
import java.util.ArrayList;

public class ClienteHandler implements Runnable {

    private static ArrayList<ClienteHandler> clientHandlers = new ArrayList<>();
    private Socket socket;
    private BufferedReader bufferedReader;
    private BufferedWriter bufferedWriter;
    private String nombreCliente;

    public ClienteHandler(Socket socket) {
        try {
            this.socket = socket;
            this.bufferedReader = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));
            this.bufferedWriter = new BufferedWriter(
                    new OutputStreamWriter(socket.getOutputStream()));

            this.nombreCliente = bufferedReader.readLine();
            clientHandlers.add(this);

            mandarMensaje("SERVER: " + nombreCliente + " se ha unido al chat");
        } catch (IOException e) {
            cerrarComunicacion();
        }
    }

    @Override
    public void run() {
        String mensajeDesdeCliente;

        while (socket.isConnected()) {
            try {
                mensajeDesdeCliente = bufferedReader.readLine();
                System.out.println(nombreCliente +" : "+mensajeDesdeCliente);
                mandarMensaje(mensajeDesdeCliente);
            } catch (IOException e) {
                cerrarComunicacion();
                break;
            }
        }
    }

    public void mandarMensaje(String mensaje) {
        for (ClienteHandler clienteHandler : clientHandlers) {
            try {
                if (!clienteHandler.nombreCliente.equals(nombreCliente)) {
                    clienteHandler.bufferedWriter.write(mensaje);
                    clienteHandler.bufferedWriter.newLine();
                    clienteHandler.bufferedWriter.flush();
                }
            } catch (IOException e) {
                cerrarComunicacion();
            }
        }
    }

    public void cerrarComunicacion() {
        clientHandlers.remove(this);
        mandarMensaje("SERVER: " + nombreCliente + " ha salido del chat");

        try {
            if (bufferedReader != null) bufferedReader.close();
            if (bufferedWriter != null) bufferedWriter.close();
            if (socket != null) socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
