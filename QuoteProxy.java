import java.net.*;
import java.util.Scanner;

public class EchoServer {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket(5000);
        byte[] buffer = new byte[1024];

        System.out.println("Quote Proxy Server running on port 5000...");

        while (true) {
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);

            // Receive client message
            socket.receive(packet);

            System.out.println("Client connected!");

            // Fetch quote from API
            Scanner s = new Scanner(
                    new URL("http://api.quotable.io/random?tags=technology").openStream());
            String webData = s.useDelimiter("\\A").next();

            // Convert quote to bytes
            byte[] responseData = webData.getBytes();

            // Create response packet using client's address & port
            DatagramPacket responsePacket = new DatagramPacket(
                    responseData,
                    responseData.length,
                    packet.getAddress(),
                    packet.getPort());

            // Send response
            socket.send(responsePacket);
        }
    }
}