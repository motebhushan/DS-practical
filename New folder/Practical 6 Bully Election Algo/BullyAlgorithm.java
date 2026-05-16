import java.io.*;
import java.util.Scanner;

// Create class BullyAlgorithm to understand how bully algorithms work
class BullyAlgorithm {
    // Declare variables and arrays for process and their status
    static int numberOfProcess;
    static int priorities[] = new int[100];
    static int status[] = new int[100];
    static int cord;

    // main() method start
    public static void main(String args[]) throws IOException {
        Scanner sc = new Scanner(System.in);
        try {
            // Get input from the user for the number of processes
            System.out.print("Enter total number of processes: ");
            numberOfProcess = sc.nextInt();
            
            int i;
            // Use for loop to set priority and status of each process
            for (i = 0; i < numberOfProcess; i++) {
                System.out.print("Status for process " + (i + 1) + " (1 for active, 0 for dead): ");
                status[i] = sc.nextInt();
                System.out.print("Priority of process " + (i + 1) + ": ");
                priorities[i] = sc.nextInt();
            }

            int ele;
            // loop for validation
            while (true) {
                System.out.print("\nEnter process which will initiate election: ");
                ele = sc.nextInt();
                if (status[ele - 1] == 0) {
                    System.out.println("Alert!! Initiated Process is Dead, Please select live Node (status==1)");
                } else {
                    break;
                }
            }

            // Call electProcess() method
            System.out.println("\n--- Election Process Started ---");
            electProcess(ele);
            System.out.println("\nAfter electing process, the final coordinator is Process " + cord);
            
        } catch (Exception e) {
            System.out.println("An error occurred while reading input: " + e.getMessage());
        }
        // ONLY ONE close statement here
        sc.close();
    }

    // Create electProcess() method
    static void electProcess(int ele) {
        ele = ele - 1;
        cord = ele + 1;
        for (int i = 0; i < numberOfProcess; i++) {
            if (priorities[ele] < priorities[i]) {
                System.out.println("Election message is sent from Process " + (ele + 1) + " to Process " + (i + 1));
                if (status[i] == 1) {
                    electProcess(i + 1);
                }
            }
        }
    }
}