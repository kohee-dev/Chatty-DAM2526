package profe;

import java.io.*;
import java.net.Socket;
import java.util.ArrayList;

public class ClienteHandler implements Runnable {

    private Socket socket;
    private ArrayList<ClienteHandler> clientHandlers=new ArrayList<>();
    private BufferedReader bufferedReader;
    private BufferedWriter bufferedWriter;
    private String nombreCliente;

    public ClienteHandler(Socket socket){
        this.socket=socket;
        try {
            this.bufferedReader=new BufferedReader(new InputStreamReader(socket.getInputStream()));
            this.bufferedWriter=new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
            this.nombreCliente=bufferedReader.readLine();
            clientHandlers.add(this);

            mandarMensaje("SERVER: Se ha unido el cliente "+nombreCliente);


        } catch (IOException e) {
            e.printStackTrace();
            cerrarComunicacion(socket,bufferedWriter,bufferedReader);
        }
    }

    public void escucharMensaje(){
        new Thread(new Runnable() {
            @Override
            public void run() {
                String mensajeDesdeChat;
                while (socket.isConnected()){
                    try {
                        mensajeDesdeChat= bufferedReader.readLine();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }

            }
        }).start();
    }

    public void quitarClienteHandler(){
        clientHandlers.remove(this);
    }
    @Override
    public void run() {
        String mensajeDesdeCiente;
        while (socket.isConnected()){
            try {
                mensajeDesdeCiente=bufferedReader.readLine();
                //mandamos mensaje
            }catch (IOException e){
                e.printStackTrace();
                cerrarComunicacion(socket,bufferedWriter,bufferedReader);
            }
        }

    }

    public void mandarMensaje(String mensaje){
        for (ClienteHandler clienteHandler:clientHandlers){
            try {
               clienteHandler.bufferedWriter.write(mensaje);
               clienteHandler.bufferedWriter.newLine();
               clienteHandler.bufferedWriter.flush();
            } catch (IOException e) {
                e.printStackTrace();
                cerrarComunicacion(socket,bufferedWriter,bufferedReader);
            }
        }


    }

    public void cerrarComunicacion(Socket socket,BufferedWriter bufferedWriter,BufferedReader bufferedReader){
        quitarClienteHandler();

        try {
            if (socket!=null){
                socket.close();
            }

            if (bufferedWriter!=null){
                bufferedWriter.close();
            }
            if (bufferedReader!=null) {
                bufferedReader.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
