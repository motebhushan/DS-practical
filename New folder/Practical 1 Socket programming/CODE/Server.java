import java.io.*;
import java.net.*;

public class Server {

    public static void main(String[] args) {

        try {

            // Create server socket
            ServerSocket serverSocket = new ServerSocket(5000);

            System.out.println("Server is waiting for client...");

            // Accept client connection
            Socket socket = serverSocket.accept();

            System.out.println("Client connected!");

            // Receive data from client
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            String message = in.readLine();

            System.out.println("Message from client: " + message);

            // Close connections
            in.close();
            socket.close();
            serverSocket.close();

        } catch (Exception e) {

            System.out.println("Error: " + e);

        }
    }
}