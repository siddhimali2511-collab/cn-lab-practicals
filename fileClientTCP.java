import java.net.*;
import java.io.*;

public class fileClientTCP {

    public static void main(String args[]) throws Exception {

        Socket s = new Socket("127.0.0.1", 3333);

        DataOutputStream dout = new DataOutputStream(s.getOutputStream());

        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));

        System.out.print("Enter file name: ");
        String fileName = br.readLine();

        FileInputStream fis = new FileInputStream(fileName);

        dout.writeUTF(fileName);
        dout.flush();

        byte[] buffer = new byte[4096];
        int bytesRead;

        while ((bytesRead = fis.read(buffer)) != -1) {
            dout.write(buffer, 0, bytesRead);
        }

        dout.flush();

        fis.close();
        dout.close();
        s.close();

        System.out.println("File sent successfully!");
    }
}
