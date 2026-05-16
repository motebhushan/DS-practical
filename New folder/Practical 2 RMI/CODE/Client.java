import java.rmi.*;
import java.util.Scanner;

public class Client {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.println("\n========== CLIENT SIDE ==========\n");

            // STEP 1
            System.out.println("STEP 1: Finding Remote Object...");
            String url = "rmi://localhost/Server";

            // STEP 2
            System.out.println("STEP 2: Contacting RMI Registry...");
            ServerIntf serverIntf =
                    (ServerIntf) Naming.lookup(url);

            // STEP 3
            System.out.println("STEP 3: Stub object received successfully.");

            // STEP 4
            System.out.println("\nSTEP 4: Taking input from user.");

            System.out.print("Enter num1: ");
            int a = sc.nextInt();

            System.out.print("Enter num2: ");
            int b = sc.nextInt();

            // STEP 5
            System.out.println("\nSTEP 5: Marshalling parameters...");
            System.out.println("Converting data into byte stream.");

            // STEP 6
            System.out.println("\nSTEP 6: Sending request to remote server through Stub.");

            // Remote Method Call
            int result = serverIntf.addition(a, b);

            // STEP 7
            System.out.println("\nSTEP 7: Receiving response from server.");

            // STEP 8
            System.out.println("STEP 8: Unmarshalling result...");
            System.out.println("Converting byte stream back into data.");

            // STEP 9
            System.out.println("\nSTEP 9: Final Result Received.");

            System.out.println("Addition is: " + result);

        } catch (Exception e) {

            System.out.println("Exception at Client: " + e);

        }

        sc.close();
    }
}