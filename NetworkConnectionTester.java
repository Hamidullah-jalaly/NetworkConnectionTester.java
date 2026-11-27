
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.io.IOException;
import java.util.Scanner;

public class NetworkConnectionTester {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("==================================");
        System.out.println("     JAVA NETWORK CONNECTION TESTER");
        System.out.println("==================================");

        // Step 1: Get hostname
        System.out.print("Enter Hostname: ");
        String hostname = input.nextLine().trim();

        if (hostname.isEmpty() || hostname.contains(" ")
                || hostname.length() > 253) {
            System.out.println("[ERROR] Invalid hostname.");
            System.out.println("[DIAGNOSTIC] Hostname is empty, contains spaces, or is too long.");
            input.close();
            return;
        }

        // Step 2: Get port
        System.out.print("Enter Port (1-65535): ");
        String portInput = input.nextLine().trim();

        int port;

        try {
            port = Integer.parseInt(portInput);

            if (port < 1 || port > 65535) {
                System.out.println("[ERROR] Port must be between 1 and 65535.");
                System.out.println("[DIAGNOSTIC] Port validation failed.");
                input.close();
                return;
            }

        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Please enter a valid numeric port.");
            System.out.println("[DIAGNOSTIC] " + e);
            input.close();
            return;
        }

        // Step 3: Get connection timeout
        System.out.print("Enter Timeout in milliseconds (e.g. 5000): ");
        String timeoutInput = input.nextLine().trim();

        int timeout;

        try {
            timeout = Integer.parseInt(timeoutInput);

            if (timeout < 1 || timeout > 120000) {
                System.out.println("[ERROR] Timeout must be between 1 and 120000 ms.");
                System.out.println("[DIAGNOSTIC] Timeout validation failed.");
                input.close();
                return;
            }

        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Timeout must be a valid number.");
            System.out.println("[DIAGNOSTIC] " + e);
            input.close();
            return;
        }

        System.out.println("\n---------- CONNECTION TEST ----------");
        System.out.println("Hostname: " + hostname);
        System.out.println("Port: " + port);
        System.out.println("Timeout: " + timeout + " ms");

        // Step 4: Resolve hostname and test TCP connection
        try {
            InetAddress address = InetAddress.getByName(hostname);

            System.out.println("Resolved IP: " + address.getHostAddress());
            System.out.println("Testing TCP connection...");

            // Step 5: Try-with-resources
            try (Socket socket = new Socket()) {

                socket.connect(
                    new InetSocketAddress(address, port),
                    timeout
                );

                System.out.println("\n[SUCCESS] Connection established!");
                System.out.println("Server: " + hostname);
                System.out.println("IP Address: " + address.getHostAddress());
                System.out.println("Port: " + port);
                System.out.println("Connection Status: CONNECTED");

            }

        } catch (UnknownHostException e) {

            System.out.println("\n[ERROR] Hostname could not be resolved.");
            System.out.println("[DIAGNOSTIC] UnknownHostException: " + e.getMessage());
            e.printStackTrace();

        } catch (SocketTimeoutException e) {

            System.out.println("\n[ERROR] Connection timed out.");
            System.out.println("[DIAGNOSTIC] SocketTimeoutException: " + e.getMessage());
            e.printStackTrace();

        } catch (ConnectException e) {

            System.out.println("\n[ERROR] Connection refused or failed.");
            System.out.println("[DIAGNOSTIC] ConnectException: " + e.getMessage());
            e.printStackTrace();

        } catch (SecurityException e) {

            System.out.println("\n[ERROR] Network access was blocked by security settings.");
            System.out.println("[DIAGNOSTIC] SecurityException: " + e.getMessage());
            e.printStackTrace();

        } catch (IOException e) {

            System.out.println("\n[ERROR] An I/O network error occurred.");
            System.out.println("[DIAGNOSTIC] IOException: " + e.getMessage());
            e.printStackTrace();

        }

        System.out.println("\n---------- TEST FINISHED ----------");

        input.close();
    }
}


