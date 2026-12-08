import java.io.*;
import java.net.*;
import java.util.*;

public class SRClient {

    private static final String HOST = "127.0.0.1";
    private static final int PORT = 5001;
    private static final int ACK_TIMEOUT_MS = 4000;

    public static void main(String[] args) {

        try (BufferedReader keyboard = new BufferedReader(
                new InputStreamReader(System.in))) {

            System.out.println("=== SELECTIVE REPEAT ARQ CLIENT ===");

            System.out.print("Enter number of frames: ");
            int n = Integer.parseInt(keyboard.readLine());

            System.out.print("Enter sequence number bits (m): ");
            int m = Integer.parseInt(keyboard.readLine());

            if (n < 1 || m < 1 || m > 30) {
                System.out.println("Invalid input.");
                return;
            }

            int maxWindow = 1 << (m - 1);
            int windowSize = Math.min(n, maxWindow);

            System.out.println("Maximum window size (2^(m-1)): "
                    + maxWindow);
            System.out.println("Calculated window size: " + windowSize);

            String[] data = new String[n + 1];

            for (int i = 1; i <= n; i++) {
                System.out.print("Enter data for Frame " + i + ": ");
                data[i] = keyboard.readLine();
            }

            try (Socket socket = new Socket(HOST, PORT);
                 DataInputStream input = new DataInputStream(
                         socket.getInputStream());
                 DataOutputStream output = new DataOutputStream(
                         socket.getOutputStream())) {

                output.writeInt(n);
                output.writeInt(windowSize);
                output.flush();

                boolean[] acked = new boolean[n + 1];
                int[] attempts = new int[n + 1];
                int base = 1;

                while (base <= n) {

                    int end = Math.min(base + windowSize - 1, n);

                    System.out.println("\nCurrent Window: "
                            + base + " to " + end);

                    for (int i = base; i <= end; i++) {
                        if (!acked[i]) {
                            attempts[i]++;

                            System.out.println("SEND Frame " + i
                                    + " | Attempt " + attempts[i]);

                            output.writeUTF(i + "|" + attempts[i]
                                    + "|" + data[i]);
                        }
                    }
                    output.flush();

                    socket.setSoTimeout(ACK_TIMEOUT_MS);
                    long start = System.currentTimeMillis();

                    while (System.currentTimeMillis() - start
                            < ACK_TIMEOUT_MS) {
                        try {
                            String reply = input.readUTF();
                            String[] parts = reply.split("\\|");

                            if (parts.length == 2
                                    && parts[0].equals("ACK")) {
                                int ack = Integer.parseInt(parts[1]);

                                if (ack >= 1 && ack <= n) {
                                    if (!acked[ack]) {
                                        acked[ack] = true;
                                        System.out.println(
                                                "RECEIVED ACK " + ack);
                                    } else {
                                        System.out.println(
                                                "Duplicate ACK " + ack);
                                    }
                                }
                            }

                            boolean complete = true;
                            for (int i = base; i <= end; i++) {
                                if (!acked[i]) {
                                    complete = false;
                                    break;
                                }
                            }
                            if (complete) {
                                break;
                            }

                        } catch (SocketTimeoutException e) {
                            break;
                        }
                    }

                    for (int i = base; i <= end; i++) {
                        if (!acked[i]) {
                            System.out.println("TIMEOUT: Frame " + i
                                    + " has no ACK.");
                            System.out.println(
                                    "Selective Repeat: only Frame "
                                            + i + " will be retransmitted.");
                        }
                    }

                    while (base <= n && acked[base]) {
                        base++;
                    }
                }

                output.writeUTF("DONE");
                output.flush();

                System.out.println("\nTransmission complete.");
                System.out.println("All frames acknowledged.");
            }

        } catch (IOException | NumberFormatException e) {
            System.out.println("Client error: " + e.getMessage());
        }
    }
}
