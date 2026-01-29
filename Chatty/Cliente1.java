package Chatty;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class Cliente1 {


        private Socket socket;
        private BufferedReader in;
        private BufferedWriter out;
        private String nombreUsuario;


    public Cliente1(Socket socket, String nombreUsuario) throws IOException {
        try{
            this.socket = socket;
            this.nombreUsuario = nombreUsuario; // FALTABA ESTA ASIGNACIÓN
            this.in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            this.out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));

        }catch (Exception e){
            e.printStackTrace();
        }



    }

    public void cerrarComu(Socket socket, BufferedReader in, BufferedWriter out){
        // ClienteHandler.clientes.remove(this); // Esto no tiene sentido aquí, Cliente1 no es un ClienteHandler
        try {
            if (in != null) in.close();
            if (out != null) out.close();
            if (socket != null) socket.close();
        } catch (IOException e) {
            e.printStackTrace();

        }
    }


    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Introduce tu nombre de usuario:");
        String nombre = scanner.nextLine();

        Socket socket1 = new Socket("localhost", 6969);
        Cliente1 cliente = new Cliente1(socket1, nombre);
        
        // Es importante iniciar la escucha de mensajes también
        cliente.escucharMensaje();
        
        cliente.mandarMensaje();
    }



    public void mandarMensaje(){
        try {
            // Enviamos el nombre de usuario al servidor primero
            out.write(nombreUsuario);
            out.newLine();
            out.flush();
            
            Scanner scanner = new Scanner(System.in);
            while (socket.isConnected()){
                String mensaje = scanner.nextLine();
                // Enviamos el mensaje escrito por el usuario
                out.write(nombreUsuario + ": " + mensaje);
                out.newLine();
                out.flush();
            }
        } catch (IOException e) {
            cerrarComu(socket, in, out);
        }
    }

    public void escucharMensaje(){
        new Thread(new Runnable() {
            @Override
            public void run() {
                String MDC;
                while (socket.isConnected()) { // Bucle para escuchar continuamente
                    try{
                         MDC = in.readLine();
                         if (MDC == null) { // Si es null, el servidor cerró la conexión
                             cerrarComu(socket, in, out);
                             break;
                         }
                        System.out.println(MDC);
                    } catch (Exception e) {
                        cerrarComu(socket, in, out);
                        break;
                    }
                }
            }
        }).start(); // FALTABA .start()
    }



}
