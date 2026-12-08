import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.List;

public class ARQClient {
    private static final String HOST = "127.0.0.1";
    private static final int PORT = 5000;
    private static final int ACK_TIMEOUT_MS = 5000;

    public static void main(String[] args) {
        try (BufferedReader keyboard = new BufferedReader(
                new InputStreamReader(System.in))) {

            System.out.println("1-Bit ARQ Client - Stop-and-Wait");

            int numberOfFrames;

            while (true) {
                System.out.print("Enter number of frames: ");

                try {
                    numberOfFrames = Integer.parseInt(keyboard.readLine());

                    if (numberOfFrames > 0) {
                        break;
                    }
                } catch (NumberFormatException ignored) {
                    // Ask again for invalid input.
                }

                System.out.println("Enter a positive number.");
            }

            List<String> frames = new ArrayList<>();

            for (int i = 0; i < numberOfFrames; i++) {
                System.out.print("Enter data for Frame "
                        + (i + 1) + ": ");
                frames.add(keyboard.readLine());
            }

            try (Socket socket = new Socket(HOST, PORT);
                    DataInputStream input = new DataInputStream(socket.getInputStream());
                    DataOutputStream output = new DataOutputStream(socket.getOutputStream())) {

                socket.setSoTimeout(ACK_TIMEOUT_MS);

                output.writeInt(numberOfFrames);
                output.flush();

                for (int i = 0; i < numberOfFrames; i++) {
                    int frameNumber = i + 1;
                    int bit = i % 2;
                    int attempt = 0;
                    boolean acknowledged = false;

                    while (!acknowledged) {
                        attempt++;

                        String message = frameNumber + "|"
                                + bit + "|" + frames.get(i);

                        System.out.println("\nSEND: Frame " + frameNumber
                                + " | Bit " + bit
                                + " | Attempt " + attempt);

                        output.writeUTF(message);
                        output.flush();

                        try {
                            String reply = input.readUTF();
                            String[] parts = reply.split("\\|");

                            String type = parts[0];
                            int ackBit = Integer.parseInt(parts[1]);
                            int ackFrame = Integer.parseInt(parts[2]);

                            if (type.equals("ACK")
                                    && ackFrame == frameNumber
                                    && ackBit == bit) {

                                System.out.println("RECEIVED ACK "
                                        + ackBit + " for Frame "
                                        + ackFrame);

                                acknowledged = true;

                            } else {
                                System.out.println(
                                        "Invalid response. Retrying frame.");
                            }

                        } catch (SocketTimeoutException timeout) {
                            System.out.println(
                                    "TIMEOUT: No ACK received within 5 seconds.");
                            System.out.println(
                                    "Retransmitting Frame " + frameNumber);
                        }
                    }
                }

                System.out.println("\nTransmission complete.");
            }

        } catch (IOException | NumberFormatException error) {
            System.out.println("Client error: " + error.getMessage());
            System.out.println(
                    "Start ARQServer.java before running the client.");
        }
    }
}
