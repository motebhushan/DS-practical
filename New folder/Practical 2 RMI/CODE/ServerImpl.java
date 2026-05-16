import java.rmi.*;
import java.rmi.server.*;

public class ServerImpl extends UnicastRemoteObject
        implements ServerIntf {

    public ServerImpl() throws RemoteException {

        System.out.println("STEP A: Server object created.");
    }

    public int addition(int a, int b)
            throws RemoteException {

        System.out.println("\n========== SERVER SIDE ==========\n");

        // STEP B
        System.out.println("STEP B: Request received from client.");

        // STEP C
        System.out.println("STEP C: Skeleton receives request internally.");

        // STEP D
        System.out.println("STEP D: Unmarshalling parameters...");
        System.out.println("Extracting original values from byte stream.");

        // STEP E
        System.out.println("\nSTEP E: Executing remote method.");
        int result = a + b;

        // STEP F
        System.out.println("STEP F: Result generated = " + result);

        // STEP G
        System.out.println("\nSTEP G: Marshalling result...");
        System.out.println("Converting result into byte stream.");

        // STEP H
        System.out.println("STEP H: Sending result back to client.");

        return result;
    }

    public int substraction(int a, int b)
            throws RemoteException {
        return a - b;
    }

    public int division(int a, int b)
            throws RemoteException {
        return a / b;
    }

    public int multiplication(int a, int b)
            throws RemoteException {
        return a * b;
    }

    public int square(int a)
            throws RemoteException {
        return a * a;
    }

    public int squareroot(int a)
            throws RemoteException {
        return (int)Math.sqrt(a);
    }

    public void palindrome(String str)
            throws RemoteException {}

    public void isequalstring(String str1, String str2)
            throws RemoteException {}
}