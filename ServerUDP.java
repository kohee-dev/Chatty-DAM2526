package udp;


import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.ArrayList;

public class ServerUDP {

    private static final int PUERTO = 5000;
    private static ArrayList<ClienteUDP> clientes = new ArrayList<>();

    public static void main(String[] args) {

        try {
            DatagramSocket socket = new DatagramSocket(PUERTO);
            System.out.println("Servidor UDP iniciado en puerto " + PUERTO);

            byte[] buffer = new byte[1024];

            while (true) {

                DatagramPacket paquete = new DatagramPacket(buffer, buffer.length);
                socket.receive(paquete);

                String mensaje = new String(paquete.getData(), 0, paquete.getLength());

                InetAddress direccion = paquete.getAddress();
                int puertoCliente = paquete.getPort();

                ClienteUDP cliente = new ClienteUDP(direccion, puertoCliente);

                if (!clientes.contains(cliente)) {
                    clientes.add(cliente);
                    System.out.println("Nuevo cliente: " + direccion + ":" + puertoCliente);
                }

                System.out.println("Mensaje recibido: " + mensaje);

                // reenviar a todos
                for (ClienteUDP c : clientes) {

                    byte[] datos = mensaje.getBytes();
                    DatagramPacket envio = new DatagramPacket(
                            datos,
                            datos.length,
                            c.direccion,
                            c.puerto
                    );

                    socket.send(envio);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

