package profe;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    private Socket socket;
    private BufferedReader bufferedReader;
    private BufferedWriter bufferedWriter;
    private String nombreCliente;

    public Client(Socket socket,String nombreCliente){

        try {
            this.socket=socket;
            this.nombreCliente=nombreCliente;
            this.bufferedReader=new BufferedReader(new InputStreamReader(socket.getInputStream()));
            this.bufferedWriter=new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
        } catch (IOException e) {
            e.printStackTrace();
            cerrarComunicacion(socket,bufferedWriter,bufferedReader);
        }

    }

    public void enviarMensaje(){
        try {
            bufferedWriter.write(nombreCliente);
            bufferedWriter.newLine();
            bufferedWriter.flush();
            Scanner scanner =new Scanner(System.in);

            while (socket.isConnected()){
                String mensaje=scanner.next();
                bufferedWriter.write(nombreCliente+" "+mensaje);
                bufferedWriter.newLine();
                bufferedWriter.flush();
            }
        }catch (IOException e){
            e.printStackTrace();
            cerrarComunicacion(socket,bufferedWriter,bufferedReader);
        }
    }


    public static void main(String[] args) throws IOException{
        Scanner scanner =new Scanner(System.in);
        System.out.println("Introduce tu nombre");
        String nombreCliente=scanner.next();


        Socket socket=new Socket("localhost",6969);
        Client client=new Client(socket,nombreCliente);
        //escucha por el mensaje
        client.enviarMensaje();
    }

    public void cerrarComunicacion(Socket socket,BufferedWriter bufferedWriter,BufferedReader bufferedReader){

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
