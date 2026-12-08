import java.io.*;
import java.net.*;

public class TCPChatClient {

    private static final String SERVER_IP = "127.0.0.1";
    private static final int PORT = 54003;

    public static void main(String[] args) {

        try (
                Socket socket = new Socket(SERVER_IP, PORT);

                BufferedReader serverInput = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));

                PrintWriter serverOutput = new PrintWriter(
                        socket.getOutputStream(), true);

                BufferedReader keyboard = new BufferedReader(
                        new InputStreamReader(System.in))) {
            System.out.println("Connected to the chat server.");

            // Receive messages independently of keyboard input
            Thread receiver = new Thread(() -> {
                try {
                    String message;

                    while ((message = serverInput.readLine()) != null) {
                        System.out.println("\n" + message);
                        System.out.print("> ");
                    }

                } catch (IOException e) {
                    System.out.println("\nConnection closed.");
                }
            });

            receiver.setDaemon(true);
            receiver.start();

            // Send messages to the server
            String message;

            while ((message = keyboard.readLine()) != null) {

                serverOutput.println(message);

                if (message.equalsIgnoreCase("/quit")) {
                    break;
                }
            }

        } catch (IOException e) {
            System.out.println(
                    "Connection failed. Start the server first. " +
                            e.getMessage());
        }
    }
}