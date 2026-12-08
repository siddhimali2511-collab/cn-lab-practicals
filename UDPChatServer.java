
import java.io.IOException;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class UDPChatServer {
    private static final int PORT = 54005;

    private static final Set<SocketAddress> peers = ConcurrentHashMap.newKeySet();

    public static void main(String[] args) {
        try (DatagramSocket server = new DatagramSocket(PORT)) {
            System.out.println(
                    "UDP chat relay listening on port " + PORT + "...");

            byte[] buffer = new byte[1200];

            while (true) {
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);

                server.receive(packet);

                SocketAddress sender = packet.getSocketAddress();

                if (peers.add(sender)) {
                    System.out.println(
                            "New peer registered. Total peers: " + peers.size());
                }

                String message = new String(
                        packet.getData(),
                        packet.getOffset(),
                        packet.getLength(),
                        StandardCharsets.UTF_8);

                String relay = packet.getAddress().getHostAddress()
                        + ": " + message;

                System.out.println(relay);

                byte[] data = relay.getBytes(StandardCharsets.UTF_8);

                for (SocketAddress peer : peers) {
                    if (!peer.equals(sender)) {
                        try {
                            DatagramPacket outgoing = new DatagramPacket(
                                    data, data.length, peer);
                            server.send(outgoing);
                        } catch (IOException e) {
                            System.out.println(
                                    "Could not send to peer: " + peer);
                        }
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }
}
