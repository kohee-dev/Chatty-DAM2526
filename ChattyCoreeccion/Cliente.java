package ChattyCoreeccion;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {
    private Socket socket;
    private BufferedReader bufferedReader;
    private BufferedWriter bufferedWriter;
    private String nombreCliente;

    public Cliente(Socket socket,String nombreCliente){
        try {
            this.socket = socket;
            this.nombreCliente = nombreCliente;
            this.bufferedReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            this.bufferedWriter = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
        }catch(IOException e){
            e.printStackTrace();

        }

    }

    public void cerrarComunicacion(Socket socket,BufferedWriter bufferedWriter, BufferedReader bufferedReader){
        try{
            if(bufferedReader != null){
                bufferedReader.close();
            }
            if(bufferedWriter != null){
                bufferedWriter.close();
            }
            if(socket != null){
                socket.close();
            }

        }catch (IOException e){
            e.printStackTrace();

        }
    }

    public void enviarMensaje(){
        try {
            Scanner scanner=new Scanner(System.in);
            while (socket.isConnected()) {
                System.out.println("Escribe el mensaje:");
                String mensaje = scanner.nextLine();
                String mensajeCompleto = nombreCliente + " : " + mensaje; // actualizar cada vez

                bufferedWriter.write(mensajeCompleto);
                bufferedWriter.newLine();
                bufferedWriter.flush();

                System.out.println(mensajeCompleto); // también te lo muestras a ti
            }
        }catch (IOException e){
            e.printStackTrace();
            cerrarComunicacion(socket,bufferedWriter,bufferedReader);
        }
    }

    public void escucharMensaje(){
        new Thread(() -> {

            while (socket.isConnected()) {
                try {
                    String mensajeDesdeChat = bufferedReader.readLine();
                    System.out.println(mensajeDesdeChat);
                } catch (IOException e) {
                    e.printStackTrace();
                    cerrarComunicacion(socket,bufferedWriter,bufferedReader);
                }
            }
        }).start();
    }

    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Introduce tu nombre:");
        String nombreCliente = scanner.nextLine();

        Socket socket = new Socket("localhost", 6969);
        Cliente cliente = new Cliente(socket, nombreCliente);

        cliente.escucharMensaje();
        cliente.enviarMensaje();
    }

}
