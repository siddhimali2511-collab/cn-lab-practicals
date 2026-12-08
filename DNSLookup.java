import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Scanner;

public class DNSLookup {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("1. URL to IP Address");
            System.out.println("2. IP Address to Hostname");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter domain name: ");
                String domain = sc.nextLine();

                InetAddress address =
                        InetAddress.getByName(domain);

                System.out.println("IP Address: "
                        + address.getHostAddress());

            } else if (choice == 2) {
                System.out.print("Enter IP Address: ");
                String ip = sc.nextLine();

                InetAddress address =
                        InetAddress.getByName(ip);

                System.out.println("Hostname: "
                        + address.getCanonicalHostName());

            } else {
                System.out.println("Invalid choice!");
            }

        } catch (UnknownHostException e) {
            System.out.println("Unable to resolve the address.");
        }

        sc.close();
    }
}

