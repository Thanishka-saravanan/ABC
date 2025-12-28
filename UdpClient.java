import java.net.*;

public class UdpClient {
    public static void main(String[] args) throws Exception {
        try (DatagramSocket socket = new DatagramSocket(9875)) { // bind to client port
            byte[] buffer = new byte[1024];
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);

            System.out.println("Client ready. Waiting for messages from server...");

            while (true) {
                socket.receive(packet); // wait for packet from server
                String msg = new String(packet.getData(), 0, packet.getLength());
                System.out.println("Server: " + msg);

                if ("exit".equalsIgnoreCase(msg)) {
                    System.out.println("Client exiting...");
                    break;
                }
            }
        }
    }
}
