import java.net.*;
import java.io.*;

public class AudioClientTCP {
    public static void main(String[] args) throws Exception {

        Socket s = new Socket("127.0.0.1", 3333);

        System.out.print("Enter audio file path: ");
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));

        String path = br.readLine();
        File file = new File(path);

        if (!file.isFile()) {
            System.out.println("Audio file not found!");
            s.close();
            return;
        }

        FileInputStream fis = new FileInputStream(file);
        OutputStream out = s.getOutputStream();

        byte[] buffer = new byte[4096];
        int bytesRead;

        while ((bytesRead = fis.read(buffer)) != -1) {
            out.write(buffer, 0, bytesRead);
        }

        out.flush();
        s.shutdownOutput();

        System.out.println("Audio sent successfully!");

        fis.close();
        s.close();
    }
}
