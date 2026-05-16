import java.util.*;

public class TokenRing {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Number of nodes
        System.out.print("Enter number of nodes in ring: ");
        int n = sc.nextInt();

        // Display ring
        System.out.println("\nRing Formed:");

        for (int i = 0; i < n; i++) {
            System.out.print(i + " -> ");
        }

        System.out.println("0");

        // Initial token position
        int token = 0;

        System.out.println("\nInitially Token is at Node 0");

        int choice;

        do {

            int sender, receiver;

            // Sender validation
            while (true) {

                System.out.print("\nEnter Sender Node: ");
                sender = sc.nextInt();

                if (sender < 0 || sender >= n) {

                    System.out.println(
                        "Enter valid sender between 0 and "
                        + (n - 1));
                }
                else {
                    break;
                }
            }

            // Receiver validation
            while (true) {

                System.out.print("Enter Receiver Node: ");
                receiver = sc.nextInt();

                if (receiver < 0 || receiver >= n) {

                    System.out.println(
                        "Enter valid receiver between 0 and "
                        + (n - 1));
                }
                else {
                    break;
                }
            }

            // Data input
            System.out.print("Enter Data to Send: ");
            int data = sc.nextInt();

            System.out.println(
                "\nSender Node "
                + sender
                + " wants to send data: "
                + data);

            // TOKEN PASSING
            System.out.println(
                "\nSTEP 1: Token Passing");

            System.out.print("Path: ");

            int i;

            for (i = token;
                 i != sender;
                 i = (i + 1) % n) {

                System.out.print(i + " -> ");
            }

            System.out.println(sender);

            System.out.println(
                "Token received by Sender Node "
                + sender);

            // DATA PASSING
            System.out.println(
                "\nSTEP 2: Data Passing");

            System.out.print("Path: ");

            for (i = sender;
                 i != receiver;
                 i = (i + 1) % n) {

                System.out.print(i + " -> ");
            }

            System.out.println(receiver);

            System.out.println(
                "\nReceiver Node "
                + receiver
                + " received Data: "
                + data);

            // Update token position
            token = sender;

            // Repeat option
            System.out.print(
                "\nDo you want to send data again?"
                + "\nEnter 1 for YES"
                + "\nEnter 0 for NO"
                + "\nChoice: ");

            choice = sc.nextInt();

        } while (choice == 1);

        sc.close();

        System.out.println("\nProgram Ended.");
    }
}