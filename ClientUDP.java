package udp;


import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class ClientUDP {

    public static void main(String[] args) {

        try {

            Scanner scanner = new Scanner(System.in);

            System.out.print("Introduce tu nombre: ");
            String nombre = scanner.nextLine();

            DatagramSocket socket = new DatagramSocket();

            InetAddress direccionServidor = InetAddress.getByName("localhost");
            int puertoServidor = 5000;

            // Thread para recibir mensajes
            new Thread(() -> {

                try {

                    byte[] buffer = new byte[1024];

                    while (true) {

                        DatagramPacket paquete = new DatagramPacket(buffer, buffer.length);
                        socket.receive(paquete);

                        String mensaje = new String(paquete.getData(), 0, paquete.getLength());
                        System.out.println(mensaje);
                    }

                } catch (Exception e) {
                    e.printStackTrace();
                }

            }).start();

            // Enviar mensajes
            while (true) {

                String mensaje = scanner.nextLine();

                String mensajeCompleto = nombre + ": " + mensaje;

                byte[] datos = mensajeCompleto.getBytes();

                DatagramPacket paquete = new DatagramPacket(
                        datos,
                        datos.length,
                        direccionServidor,
                        puertoServidor
                );

                socket.send(paquete);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

