import java.net.*;
import java.io.*;

public class AudioServerTCP {
    public static void main(String[] args) throws Exception {

        ServerSocket ss = new ServerSocket(3333);
        System.out.println("Audio Server started...");
        System.out.println("Waiting for client...");

        Socket s = ss.accept();
        System.out.println("Client connected!");

        InputStream in = s.getInputStream();
        FileOutputStream fos = new FileOutputStream("received_audio.mp3");

        byte[] buffer = new byte[4096];
        int bytesRead;

        while ((bytesRead = in.read(buffer)) != -1) {
            fos.write(buffer, 0, bytesRead);
        }

        fos.close();
        s.close();
        ss.close();

        System.out.println("Audio received successfully!");
        System.out.println("Saved as received_audio.mp3");
    }
}
