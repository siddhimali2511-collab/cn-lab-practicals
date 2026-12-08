import java.io.*;
import java.net.*;
import java.util.*;

public class GBNClient {

    private static final String HOST = "127.0.0.1";
    private static final int PORT = 5000;
    private static final int ACK_TIMEOUT_MS = 4000;

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            System.out.println("Go-Back-N ARQ Client");

            System.out.print("Enter number of frames: ");
            int numberOfFrames = sc.nextInt();
            sc.nextLine();

            if (numberOfFrames < 1) {
                System.out.println("Number of frames must be positive.");
                return;
            }

            System.out.print("Enter number of sequence number bits (m): ");
            int m = sc.nextInt();
            sc.nextLine();

            if (m < 1 || m > 30) {
                System.out.println("Enter m between 1 and 30.");
                return;
            }

            int maxWindowSize = (1 << m) - 1;
            int windowSize = Math.min(numberOfFrames, maxWindowSize);

            System.out.println("Maximum window size (2^m - 1): "
                    + maxWindowSize);
            System.out.println("Calculated window size: " + windowSize);

            String[] frames = new String[numberOfFrames + 1];

            for (int i = 1; i <= numberOfFrames; i++) {
                System.out.print("Enter data for Frame " + i + ": ");
                frames[i] = sc.nextLine();
            }

            try (Socket socket = new Socket(HOST, PORT);
                    DataInputStream input = new DataInputStream(
                            socket.getInputStream());
                    DataOutputStream output = new DataOutputStream(
                            socket.getOutputStream())) {

                socket.setSoTimeout(ACK_TIMEOUT_MS);

                output.writeInt(numberOfFrames);
                output.writeInt(windowSize);
                output.flush();

                int base = 1;
                int[] attempts = new int[numberOfFrames + 1];

                while (base <= numberOfFrames) {

                    int windowEnd = Math.min(
                            base + windowSize - 1, numberOfFrames);

                    System.out.println("\nCurrent Window: "
                            + base + " to " + windowEnd);

                    // Send every outstanding frame in the window.
                    for (int i = base; i <= windowEnd; i++) {
                        attempts[i]++;

                        System.out.println("SEND: Frame " + i
                                + " | Attempt " + attempts[i]);

                        output.writeUTF("FRAME|" + i + "|"
                                + attempts[i] + "|" + frames[i]);
                    }
                    output.flush();

                    int highestACK = base - 1;

                    while (highestACK < windowEnd) {
                        try {
                            String reply = input.readUTF();
                            String[] parts = reply.split("\\|");

                            if (parts[0].equals("ACK")) {
                                int ack = Integer.parseInt(parts[1]);

                                System.out.println(
                                        "RECEIVED CUMULATIVE ACK " + ack);

                                if (ack > highestACK && ack <= numberOfFrames) {
                                    highestACK = ack;
                                }
                            }

                        } catch (SocketTimeoutException e) {
                            System.out.println(
                                    "TIMEOUT: ACK not received.");
                            break;
                        }
                    }

                    if (highestACK >= base) {
                        base = highestACK + 1;
                        System.out.println(
                                "Sliding window. New base: " + base);
                    } else {
                        System.out.println(
                                "No ACK received. Retransmitting from Frame "
                                        + base);
                    }
                }

                output.writeUTF("DONE");
                output.flush();

                System.out.println("\nTransmission complete.");
                System.out.println("All frames acknowledged.");
            }

        } catch (IOException | InputMismatchException e) {
            System.out.println("Client error: " + e.getMessage());
        }
    }
}
