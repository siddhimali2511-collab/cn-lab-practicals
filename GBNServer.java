import java.io.*;
import java.net.*;

public class GBNServer {

    private static final int PORT = 5000;

    public static void main(String[] args) {

        boolean firstBatch = true;

        System.out.println("Go-Back-N ARQ Server started on port " + PORT);

        try (ServerSocket serverSocket = new ServerSocket(PORT);
                Socket socket = serverSocket.accept();
                DataInputStream input = new DataInputStream(
                        socket.getInputStream());
                DataOutputStream output = new DataOutputStream(
                        socket.getOutputStream())) {

            System.out.println("Client connected!");

            int numberOfFrames = input.readInt();
            int windowSize = input.readInt();

            System.out.println("Total frames: " + numberOfFrames);
            System.out.println("Window size: " + windowSize);
            System.out.println("Demo mode: first batch of ACKs will be lost.");

            int expectedFrame = 1;
            int lastAcknowledged = 0;

            while (true) {

                String message = input.readUTF();

                if (message.equals("DONE")) {
                    System.out.println(
                            "\nClient confirmed transmission completion.");
                    break;
                }

                String[] parts = message.split("\\|", 4);

                int frameNumber = Integer.parseInt(parts[1]);
                int attempt = Integer.parseInt(parts[2]);
                String data = parts[3];

                System.out.println("\nReceived Frame " + frameNumber
                        + " | Attempt " + attempt + " | Data: " + data);

                if (frameNumber == expectedFrame) {

                    System.out.println("Frame accepted and delivered.");
                    lastAcknowledged = frameNumber;
                    expectedFrame++;

                } else if (frameNumber < expectedFrame) {

                    System.out.println(
                            "Duplicate frame detected. Not delivered again.");

                } else {

                    System.out.println("Out-of-order frame discarded.");
                    System.out.println("Expected Frame " + expectedFrame);
                }

                // Deliberately drop ACKs for the first transmission batch.
                if (firstBatch && attempt == 1) {

                    System.out.println("ACK " + lastAcknowledged
                            + " LOST!");

                } else {

                    output.writeUTF("ACK|" + lastAcknowledged);
                    output.flush();

                    System.out.println("Cumulative ACK "
                            + lastAcknowledged + " sent.");
                }

                // End forced-loss phase once retransmission begins.
                if (attempt > 1) {
                    firstBatch = false;
                }
            }

            System.out.println("All frames received successfully.");

        } catch (IOException | NumberFormatException e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }
}
