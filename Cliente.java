package TCP;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {
    private Socket socket;
    private BufferedReader bufferedReader;
    private BufferedWriter bufferedWriter;
    private String nombreUsuario;

    public Cliente(Socket socket, String nombreUsuario) {

        try {
            this.socket = socket;
            this.nombreUsuario = nombreUsuario;
            this.bufferedReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            this.bufferedWriter = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
        } catch (IOException e) {
            e.printStackTrace();
            cerrarComunicacion(socket, bufferedWriter, bufferedReader);
        }
    }

    public void cerrarComunicacion(Socket socket, BufferedWriter bufferedWriter, BufferedReader bufferedReader){
        try{
            if (socket != null) {
                socket.close();
            }
            if (bufferedReader != null) {
                bufferedReader.close();
            }
            if (bufferedWriter != null) {
                bufferedWriter.close();
            }
            bufferedReader.close();
            bufferedWriter.close();
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void enviarMensaje(){
        try{
            bufferedWriter.write(nombreUsuario);
            bufferedWriter.newLine();
            bufferedWriter.flush();
            Scanner scanner = new Scanner(System.in);
            while (socket.isConnected()){
                System.out.println("Escribe el mensaje: ");
                String mensaje = scanner.next();
                bufferedWriter.write(nombreUsuario + " : " + mensaje);
                bufferedWriter.newLine();
                bufferedWriter.flush();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void escucharMensaje() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                String mensajeChat;
                while (socket.isConnected()) {
                    try {
                        mensajeChat = bufferedReader.readLine();
                        System.out.println(mensajeChat);
                    } catch (IOException e) {
                        cerrarComunicacion(socket, bufferedWriter, bufferedReader);
                    }
                }
            }
        }).start();
    }

    static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Introduce tu nombre");
        String nombreCliente = scanner.next();

        Socket socket1 = new Socket("localhost",5000);
        Cliente cliente = new Cliente(socket1,nombreCliente);
        //escucha por el mensaje
        cliente.escucharMensaje();
        //envia mensaje
        cliente.enviarMensaje();
    }
}
