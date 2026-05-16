import java.rmi.*;
import java.rmi.registry.LocateRegistry;

public class Server {

    public static void main(String[] args) {

        try {

            // Start registry programmatically
            LocateRegistry.createRegistry(1099);

            // Create object
            ServerImpl serverimpl = new ServerImpl();

            // Bind object
            Naming.rebind("rmi://localhost/Server", serverimpl);

            System.out.println("Server started!");

        } catch (Exception e) {

            System.out.println("Exception at server: " + e);

        }
    }
}