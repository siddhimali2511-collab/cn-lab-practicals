import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;

public class UDPFileSender {
    private static final String RECEIVER_IP = "127.0.0.1";
    private static final int PORT = 5000;
    private static final int CHUNK_SIZE = 1000;
    private static final int TIMEOUT = 1000;
    private static final int MAX_RETRIES = 10;

    public static void main(String[] args) {
        String filePath = "C:\\Desktop\\TY-SEM 1\\CN\\Final lab\\sample_image.png";
        File file = new File(filePath);

        if (!file.exists()) {
            System.out.println("File not found: " + filePath);
            return;
        }

        try (DatagramSocket socket = new DatagramSocket();
                FileInputStream input = new FileInputStream(file)) {

            socket.setSoTimeout(TIMEOUT);
            InetAddress address = InetAddress.getByName(RECEIVER_IP);

            sendAndWait(socket, address,
                    ("FILE:" + file.getName()).getBytes(StandardCharsets.UTF_8));

            sendAndWait(socket, address,
                    ("SIZE:" + file.length()).getBytes(StandardCharsets.UTF_8));

            byte[] buffer = new byte[CHUNK_SIZE];
            int count;
            int sequence = 0;
            long total = 0;

            while ((count = input.read(buffer)) != -1) {
                ByteArrayOutputStream bytes = new ByteArrayOutputStream();
                DataOutputStream data = new DataOutputStream(bytes);

                data.writeInt(sequence);
                data.write(buffer, 0, count);

                sendAndWait(socket, address, bytes.toByteArray());

                total += count;
                sequence++;

                System.out.println("Sent " + total + "/" + file.length() + " bytes");
            }

            sendAndWait(socket, address, "END".getBytes(StandardCharsets.UTF_8));
            System.out.println("File sent successfully!");

        } catch (IOException e) {
            System.out.println("Sender error: " + e.getMessage());
        }
    }

    private static void sendAndWait(DatagramSocket socket,
            InetAddress address, byte[] bytes)
            throws IOException {

        DatagramPacket packet = new DatagramPacket(bytes, bytes.length, address, PORT);

        byte[] ackBuffer = new byte[100];

        for (int attempt = 1; attempt <= MAX_RETRIES; attempt++) {
            socket.send(packet);

            try {
                DatagramPacket ack = new DatagramPacket(ackBuffer, ackBuffer.length);
                socket.receive(ack);
                return;
            } catch (SocketTimeoutException e) {
                System.out.println("Retry " + attempt + "...");
            }
        }

        throw new IOException("No ACK received after retries.");
    }
}
