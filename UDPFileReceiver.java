import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;

public class UDPFileReceiver {
    private static final int PORT = 5000;
    private static final int BUFFER_SIZE = 1500;

    public static void main(String[] args) {
        FileOutputStream output = null;

        try (DatagramSocket socket = new DatagramSocket(PORT)) {
            System.out.println("UDP Receiver started on port " + PORT);
            System.out.println("Waiting for sender...");

            InetAddress senderAddress = null;
            int senderPort = -1;

            // Receive filename
            DatagramPacket packet = receive(socket, BUFFER_SIZE);
            senderAddress = packet.getAddress();
            senderPort = packet.getPort();

            String message = new String(packet.getData(), 0,
                    packet.getLength(), StandardCharsets.UTF_8);

            if (!message.startsWith("FILE:")) {
                throw new IOException("Expected filename.");
            }

            String fileName = new File(message.substring(5)).getName();
            acknowledge(socket, senderAddress, senderPort);
            System.out.println("File: " + fileName);

            // Receive file size
            packet = receive(socket, BUFFER_SIZE);
            message = new String(packet.getData(), 0,
                    packet.getLength(), StandardCharsets.UTF_8);

            if (!message.startsWith("SIZE:")) {
                throw new IOException("Expected file size.");
            }

            long expectedSize = Long.parseLong(message.substring(5));
            acknowledge(socket, senderAddress, senderPort);

            File folder = new File("received_files");
            if (!folder.exists() && !folder.mkdirs()) {
                throw new IOException("Could not create output folder.");
            }

            File destination = new File(folder, fileName);
            output = new FileOutputStream(destination);

            long totalReceived = 0;
            int expectedSequence = 0;

            while (true) {
                packet = receive(socket, BUFFER_SIZE);
                message = new String(packet.getData(), 0,
                        packet.getLength(), StandardCharsets.UTF_8);

                if ("END".equals(message)) {
                    acknowledge(socket, senderAddress, senderPort);
                    break;
                }

                DataInputStream data = new DataInputStream(
                        new ByteArrayInputStream(
                                packet.getData(), 0, packet.getLength()));

                int sequence = data.readInt();
                int payloadLength = packet.getLength() - 4;

                if (sequence == expectedSequence) {
                    output.write(packet.getData(), 4, payloadLength);
                    totalReceived += payloadLength;
                    expectedSequence++;
                    System.out.println("Received " + totalReceived
                            + "/" + expectedSize + " bytes");
                }

                // ACK the last accepted packet; duplicate packets are not written twice.
                int acknowledgedSequence = expectedSequence - 1;
                byte[] ackData = String.valueOf(acknowledgedSequence)
                        .getBytes(StandardCharsets.UTF_8);

                DatagramPacket ack = new DatagramPacket(
                        ackData, ackData.length, senderAddress, senderPort);
                socket.send(ack);
            }

            output.close();
            output = null;

            if (totalReceived != expectedSize) {
                System.out.println("WARNING: Expected " + expectedSize
                        + " bytes but received " + totalReceived + ".");
            } else {
                System.out.println("File received successfully!");
            }

            System.out.println("Saved at: " + destination.getAbsolutePath());

        } catch (IOException | NumberFormatException e) {
            System.out.println("Receiver error: " + e.getMessage());
        } finally {
            if (output != null) {
                try {
                    output.close();
                } catch (IOException ignored) {
                }
            }
        }
    }

    private static DatagramPacket receive(DatagramSocket socket, int size)
            throws IOException {
        byte[] buffer = new byte[size];
        DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
        socket.receive(packet);
        return packet;
    }

    private static void acknowledge(DatagramSocket socket,
            InetAddress address, int port)
            throws IOException {
        byte[] ackData = "ACK".getBytes(StandardCharsets.UTF_8);
        socket.send(new DatagramPacket(ackData, ackData.length, address, port));
    }
}
