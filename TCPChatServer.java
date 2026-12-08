import java.io.*;
import java.net.*;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class TCPChatServer {

    private static final int PORT = 54003;

    // Stores client names and their individual connections
    private static final Map<String, ClientHandler> clients = new ConcurrentHashMap<>();

    // Send a message from the server to one specific client
    static void replyFromServer(String clientName, String message) {
        ClientHandler client = clients.get(clientName);

        if (client != null) {
            client.sendMessage("[SERVER]: " + message);
            System.out.println("Reply sent to " + clientName);
        } else {
            System.out.println("Client not found: " + clientName);
        }
    }

    // Handles communication with one client
    static class ClientHandler implements Runnable {

        private final Socket socket;
        private PrintWriter out;
        private String name;

        ClientHandler(Socket socket) {
            this.socket = socket;
        }

        // Send a message through this client's connection
        void sendMessage(String message) {
            if (out != null) {
                out.println(message);
            }
        }

        public void run() {
            try (
                    BufferedReader in = new BufferedReader(
                            new InputStreamReader(socket.getInputStream()))) {
                out = new PrintWriter(socket.getOutputStream(), true);

                out.println("Enter your name:");
                name = in.readLine();

                if (name == null || name.trim().isEmpty()) {
                    name = "Guest";
                }

                name = name.trim();

                // Make sure client names are unique
                String originalName = name;
                int count = 1;

                while (clients.putIfAbsent(name, this) != null) {
                    name = originalName + count++;
                }

                out.println("Welcome, " + name + "!");
                out.println("Commands:");
                out.println("/to <name> <message> - message another client");
                out.println("/reply <message> - reply to your last private sender");
                out.println("/quit - disconnect");

                System.out.println(name + " connected.");

                String message;
                String lastSender = null;

                while ((message = in.readLine()) != null) {

                    if (message.equalsIgnoreCase("/quit")) {
                        break;
                    }

                    // Send a private message to another client
                    if (message.startsWith("/to ")) {

                        String[] parts = message.split("\\s+", 3);

                        if (parts.length < 3) {
                            sendMessage("Usage: /to <name> <message>");
                            continue;
                        }

                        String recipientName = parts[1];
                        String text = parts[2];

                        ClientHandler recipient = clients.get(recipientName);

                        if (recipient == null) {
                            sendMessage("Client not found: " + recipientName);
                        } else {
                            recipient.sendMessage(
                                    "[Private from " + name + "]: " + text);

                            sendMessage(
                                    "[Private to " + recipientName + "]: " + text);

                            System.out.println(
                                    name + " -> " + recipientName + ": " + text);
                        }

                    } else if (message.startsWith("/reply ")) {

                        if (lastSender == null) {
                            sendMessage("No private sender to reply to yet.");
                            continue;
                        }

                        ClientHandler recipient = clients.get(lastSender);

                        if (recipient == null) {
                            sendMessage("That client is no longer connected.");
                            lastSender = null;
                        } else {
                            String text = message.substring(7);

                            recipient.sendMessage(
                                    "[Private from " + name + "]: " + text);

                            sendMessage(
                                    "[Private to " + lastSender + "]: " + text);

                            System.out.println(
                                    name + " -> " + lastSender + ": " + text);
                        }

                    } else if (message.startsWith("/")) {
                        sendMessage("Unknown command.");

                    } else {
                        // Ordinary messages go only to the server
                        System.out.println(name + ": " + message);
                        sendMessage("Server received: " + message);
                    }
                }

            } catch (IOException e) {
                System.out.println(
                        "Connection error: " + e.getMessage());

            } finally {
                if (name != null) {
                    clients.remove(name, this);
                }

                try {
                    socket.close();
                } catch (IOException ignored) {
                }

                System.out.println(name + " disconnected.");
            }
        }
    }

    public static void main(String[] args) {

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {

            System.out.println(
                    "Unicast TCP chat server listening on port " + PORT);

            // Read replies typed by the server operator
            Thread consoleThread = new Thread(() -> {

                BufferedReader console = new BufferedReader(
                        new InputStreamReader(System.in));

                try {
                    while (true) {
                        System.out.print(
                                "\nEnter recipient and message (name: message): ");

                        String input = console.readLine();

                        if (input == null) {
                            break;
                        }

                        int separator = input.indexOf(':');

                        if (separator == -1) {
                            System.out.println(
                                    "Format: name: message");
                            continue;
                        }

                        String clientName = input.substring(0, separator).trim();

                        String message = input.substring(separator + 1).trim();

                        if (clientName.isEmpty() || message.isEmpty()) {
                            System.out.println(
                                    "Both client name and message are required.");
                            continue;
                        }

                        replyFromServer(clientName, message);
                    }

                } catch (IOException e) {
                    System.out.println(
                            "Console input error: " + e.getMessage());
                }
            });

            consoleThread.setDaemon(true);
            consoleThread.start();

            // Accept multiple clients
            while (true) {
                Socket socket = serverSocket.accept();

                ClientHandler handler = new ClientHandler(socket);

                System.out.println(
                        "Client connected from: " +
                                socket.getInetAddress());

                new Thread(handler).start();
            }

        } catch (IOException e) {
            System.out.println(
                    "Server error: " + e.getMessage());
        }
    }
}