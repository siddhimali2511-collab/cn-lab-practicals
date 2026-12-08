import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class ARQServer {
    private static final int PORT = 5000;

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        System.out.println("1-Bit ARQ Server - Stop-and-Wait");

        System.out.print("Simulate loss of the first ACK? (y/n): ");
        boolean simulateAckLoss = keyboard.nextLine().trim().equalsIgnoreCase("y");

        boolean ackDropped = false;

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Server waiting on port " + PORT + "...");

            try (Socket socket = serverSocket.accept();
                    DataInputStream input = new DataInputStream(socket.getInputStream());
                    DataOutputStream output = new DataOutputStream(socket.getOutputStream())) {

                System.out.println("Client connected: "
                        + socket.getInetAddress());

                int numberOfFrames = input.readInt();
                int nextFrame = 1;
                int expectedBit = 0;

                while (nextFrame <= numberOfFrames) {
                    String message = input.readUTF();
                    String[] parts = message.split("\\|", 3);

                    int frameNumber = Integer.parseInt(parts[0]);
                    int bit = Integer.parseInt(parts[1]);
                    String data = parts[2];

                    System.out.println("\nRECEIVED: Frame " + frameNumber
                            + " | Bit " + bit
                            + " | Data: " + data);

                    if (frameNumber == nextFrame
                            && bit == expectedBit) {

                        System.out.println("Frame accepted and delivered.");

                        // Mark this frame as received.
                        nextFrame++;
                        expectedBit = 1 - expectedBit;

                        if (simulateAckLoss && !ackDropped) {
                            System.out.println(
                                    "SIMULATION: First ACK lost!");
                            ackDropped = true;
                            continue;
                        }

                        output.writeUTF(
                                "ACK|" + bit + "|" + frameNumber);
                        output.flush();

                        System.out.println("ACK " + bit
                                + " sent for Frame " + frameNumber);

                    } else if (frameNumber < nextFrame) {
                        // Duplicate frame: do not deliver the data again.
                        System.out.println(
                                "Duplicate frame detected. Data not delivered again.");

                        output.writeUTF(
                                "ACK|" + bit + "|" + frameNumber);
                        output.flush();

                        System.out.println("ACK " + bit
                                + " resent for Frame " + frameNumber);

                    } else {
                        System.out.println(
                                "Unexpected frame or sequence bit.");

                        output.writeUTF(
                                "NACK|" + expectedBit + "|" + nextFrame);
                        output.flush();
                    }
                }

                System.out.println("\nAll frames received successfully.");
            }

        } catch (IOException | NumberFormatException error) {
            System.out.println("Server error: " + error.getMessage());
        }
    }
}
