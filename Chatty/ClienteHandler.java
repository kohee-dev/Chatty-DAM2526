package Chatty;

import java.io.*;
import java.net.Socket;
import java.util.ArrayList;

public class ClienteHandler implements Runnable{

    private Socket socket;
    public static ArrayList <ClienteHandler> clientes = new ArrayList<>();
    private BufferedReader in;
    private BufferedWriter out;
    private String nombre;



    public ClienteHandler(Socket socket) {

        try {
            this.socket = socket;
            this.in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            this.out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
            this.nombre = in.readLine();
            this.clientes.add(this);
        } catch (IOException e){
            cerrarComu(socket, in, out);
        }

    }


    public void quitarCliente(){
        clientes.remove(this);
    }


    @Override
    public void run(){
        String mensajeDesdeCliente;

        while (socket.isConnected()){
        try{

            mensajeDesdeCliente = in.readLine();

        }catch (Exception e){

            e.printStackTrace();
        }
        }
    }



    public void mandarMensaje(String mensaje){
        for (ClienteHandler cliente : clientes){
            try {
                // CORRECCIÓN: Usar 'cliente.out' para enviar al cliente de la lista,
                // no 'out' (que sería enviarse a sí mismo repetidamente).
                cliente.out.write(mensaje);
                cliente.out.newLine();
                cliente.out.flush();
            } catch (IOException e) {
                // Si falla enviar a un cliente específico, cerramos su conexión
                cliente.cerrarComu(cliente.socket, cliente.in, cliente.out);
            }
        }
    }




    public void cerrarComu(Socket socket, BufferedReader in, BufferedWriter out){
        ClienteHandler.clientes.remove(this); // Nos quitamos de la lista
        try {
            if (in != null) in.close();
            if (out != null) out.close();
            if (socket != null) socket.close();
        } catch (IOException e) {
            e.printStackTrace();

        }
    }

}

