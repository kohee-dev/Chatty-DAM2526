package Chatty;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

   private ServerSocket serverSocket;


    public Server(ServerSocket serverSocket) {
        this.serverSocket = serverSocket;
    }


    public void iniciarServer(){

        try{
            while (!serverSocket.isClosed()){
                Socket socket = serverSocket.accept();
                System.out.println("Cliente Nuevo Conectado");
                ClienteHandler clienteHandler = new ClienteHandler(socket);

                Thread thread = new Thread(clienteHandler);
                thread.start();
            }
        } catch (IOException e) {
            System.err.println("Error en el servidor");
            cerrarServer();
        }
    }


    public void cerrarServer(){

            try {
                if (serverSocket != null) {

                }else {
                    serverSocket.close();
                }
            } catch (IOException e) {
            e.printStackTrace();
        }

    }


    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(6969);
        Server server = new Server(serverSocket);
        server.iniciarServer();

    }

}
