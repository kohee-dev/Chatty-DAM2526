package udp;


import java.net.InetAddress;

public class ClienteUDP {

    InetAddress direccion;
    int puerto;

    public ClienteUDP(InetAddress direccion, int puerto) {
        this.direccion = direccion;
        this.puerto = puerto;
    }

    @Override
    public boolean equals(Object obj) {

        if (!(obj instanceof ClienteUDP)) return false;

        ClienteUDP otro = (ClienteUDP) obj;

        return this.direccion.equals(otro.direccion) && this.puerto == otro.puerto;
    }
}

