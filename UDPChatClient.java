
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicBoolean;

public class UDPChatClient {
    private static final String SERVER_IP = "127.0.0.1";
    private static final int PORT = 54005;

    public static void main(String[] args) {
        try (
                DatagramSocket socket = new DatagramSocket();
                BufferedReader keyboard = new BufferedReader(
                        new InputStreamReader(System.in))) {
            socket.setSoTimeout(500);

            InetAddress serverAddress = InetAddress.getByName(SERVER_IP);

            AtomicBoolean running = new AtomicBoolean(true);

            Thread receiver = new Thread(() -> {
                byte[] buffer = new byte[1200];

                while (running.get()) {
                    try {
                        DatagramPacket packet = new DatagramPacket(buffer, buffer.length);

                        socket.receive(packet);

                        String message = new String(
                                packet.getData(),
                                packet.getOffset(),
                                packet.getLength(),
                                StandardCharsets.UTF_8);

                        System.out.println(
                                "\n[peer] " + message + "\n> ");
                    } catch (SocketTimeoutException e) {
                        // Check running status and continue.
                    } catch (IOException e) {
                        if (running.get()) {
                            System.out.println(
                                    "Receive error: " + e.getMessage());
                        }
                        break;
                    }
                }
            });

            receiver.start();

            System.out.println(
                    "Connected to UDP relay. Type messages; "
                            + "use /quit to exit.");
            System.out.print("> ");

            String line;

            while ((line = keyboard.readLine()) != null) {
                if (line.equals("/quit")) {
                    break;
                }

                byte[] data = line.getBytes(StandardCharsets.UTF_8);

                DatagramPacket packet = new DatagramPacket(
                        data,
                        data.length,
                        serverAddress,
                        PORT);

                socket.send(packet);
                System.out.print("> ");
            }

            running.set(false);
            socket.close();
            receiver.join();

        } catch (IOException | InterruptedException e) {
            System.out.println("Client error: " + e.getMessage());
            Thread.currentThread().interrupt();
        }
    }
}
