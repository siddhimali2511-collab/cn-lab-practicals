import java.net.*;
import java.io.*;

public class VideoClientTCP {
    public static void main(String[] args) throws Exception {

        Socket s = new Socket("127.0.0.1", 3334);

        System.out.print("Enter video file path: ");
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));

        String path = br.readLine();
        File file = new File(path);

        if (!file.isFile()) {
            System.out.println("Video file not found!");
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

        System.out.println("Video sent successfully!");

        fis.close();
        s.close();
    }
}
