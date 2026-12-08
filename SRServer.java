
import java.io.*;
import java.net.*;

public class SRServer {

    private static final int PORT = 5001;
    private static final int FRAME_TO_DROP_ACK = 2;

    public static void main(String[] args) {

        System.out.println("=== SELECTIVE REPEAT ARQ SERVER ===");
        System.out.println("Server started on port " + PORT);

        try (ServerSocket server = new ServerSocket(PORT);
             Socket socket = server.accept();
             DataInputStream input = new DataInputStream(
                     socket.getInputStream());
             DataOutputStream output = new DataOutputStream(
                     socket.getOutputStream())) {

            System.out.println("Client connected.");

            int n = input.readInt();
            int windowSize = input.readInt();

            System.out.println("Number of frames: " + n);
            System.out.println("Calculated window size: " + windowSize);
            System.out.println("Demo: ACK for Frame "
                    + FRAME_TO_DROP_ACK
                    + " will be lost on its first attempt.");

            boolean[] received = new boolean[n + 1];
            int framesReceived = 0;
            boolean ackLossSimulated = false;

            while (true) {

                String message = input.readUTF();

                if (message.equals("DONE")) {
                    System.out.println("\nClient finished transmission.");
                    break;
                }

                String[] parts = message.split("\\|", 3);
                int frame = Integer.parseInt(parts[0]);
                int attempt = Integer.parseInt(parts[1]);
                String data = parts[2];

                System.out.println("\nReceived Frame " + frame
                        + " | Attempt " + attempt
                        + " | Data: " + data);

                if (frame < 1 || frame > n) {
                    System.out.println("Invalid frame discarded.");
                    continue;
                }

                if (received[frame]) {
                    System.out.println(
                            "Duplicate frame detected; data not delivered again.");
                } else {
                    received[frame] = true;
                    framesReceived++;

                    System.out.println("Frame accepted and stored.");
                    System.out.println("Frames received: "
                            + framesReceived + "/" + n);
                }

                // Deliberately lose one ACK, exactly once.
                if (frame == FRAME_TO_DROP_ACK
                        && attempt == 1
                        && !ackLossSimulated) {

                    ackLossSimulated = true;
                    System.out.println(
                            "SIMULATED ACK LOSS: ACK " + frame
                                    + " was not sent!");

                } else {
                    output.writeUTF("ACK|" + frame);
                    output.flush();

                    System.out.println("Automatic ACK "
                            + frame + " sent.");
                }
            }

            System.out.println("\nAll frames received successfully.");
            System.out.println("Selective Repeat transmission complete.");

        } catch (IOException | NumberFormatException e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }
}
