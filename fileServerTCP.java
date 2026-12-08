import java.net.*;
import java.io.*;

public class fileServerTCP {
    public static void main(String args[]) throws Exception {

        ServerSocket ss = new ServerSocket(3333);

        System.out.println("Server started...");
        System.out.println("Waiting for client...");

        Socket s = ss.accept();

        System.out.println("Client connected!");

        DataInputStream din = new DataInputStream(s.getInputStream());

        String fileName = din.readUTF();

        System.out.println("Receiving file: " + fileName);

        FileOutputStream fos = new FileOutputStream("received_" + fileName);

        byte[] buffer = new byte[4096];
        int bytesRead;

        while ((bytesRead = din.read(buffer)) != -1) {
            fos.write(buffer, 0, bytesRead);
        }

        fos.close();
        din.close();
        s.close();
        ss.close();

        System.out.println("File received successfully!");
        System.out.println("Saved as: received_" + fileName);
    }
}
