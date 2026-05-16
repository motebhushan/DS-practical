import java.io.*;
import java.net.*;

public class Client {

    public static void main(String[] args) {

        try {

            // Connect to server
            Socket socket = new Socket("127.0.0.1", 5000);

            // Send data to server
            PrintWriter out = new PrintWriter(
                    socket.getOutputStream(), true);

            out.println("Hello Server!");

            System.out.println("Message sent to server.");

            // Close connections
            out.close();
            socket.close();

        } catch (Exception e) {

            System.out.println("Error: " + e);

        }
    }
}