import java.net.*;
import java.util.Scanner;

public class UdpServer {
    public static void main(String[] args) throws Exception {
        try (DatagramSocket socket = new DatagramSocket(9876);
             Scanner sc = new Scanner(System.in)) {
            
            InetAddress clientAddr = InetAddress.getByName("localhost");
            System.out.println("Server ready. Type messages (type 'exit' to quit).");

            while (true) {
                String msg = sc.nextLine();
                byte[] data = msg.getBytes();

                DatagramPacket packet = new DatagramPacket(data, data.length, clientAddr, 9875);
                socket.send(packet);

                if ("exit".equalsIgnoreCase(msg)) break;
            }
        }
    }
}
