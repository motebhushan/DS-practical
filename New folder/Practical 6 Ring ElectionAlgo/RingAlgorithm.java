
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;

public class RingAlgorithm {
    public static void main(String[] args) {
        int thisProcessId, numProcesses, failedID;

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of processes: ");
        numProcesses = scanner.nextInt();

        // while loop for validation (Fixed && to ||)
        while (true) {
            System.out.print("Enter the ID of the process initiating the election (between 1 and " + numProcesses + "): ");
            thisProcessId = scanner.nextInt();
            if (thisProcessId <= 0 || thisProcessId > numProcesses) {
                System.out.println("Please enter correct input");
            } else {
                break;
            }
        }

        // while loop for validation (Fixed && to ||)
        while (true) {
            System.out.print("Enter the ID of the process which failed: ");
            failedID = scanner.nextInt();
            if (failedID <= 0 || failedID > numProcesses) {
                System.out.println("Please enter correct input");
            } else {
                break;
            }
        }

        // Initialize the ring
        RingProcess[] ring = new RingProcess[numProcesses];
        for (int i = 0; i < numProcesses; i++) {
            ring[i] = new RingProcess(i + 1);
        }

        // Set the next process in the ring for each process
        for (int i = 0; i < numProcesses; i++) {
            ring[i].setNextProcess(ring[(i + 1) % numProcesses]);
        }

        // Start the election
        System.out.println("\n--- Election Process Started ---");
        ring[thisProcessId - 1].startElection(failedID, numProcesses);
        scanner.close();
    }
}

class RingProcess {
    private int processId;
    private RingProcess nextProcess;
    private boolean isLeader;

    public RingProcess(int processId) {
        this.processId = processId;
        this.isLeader = false;
    }

    public void setNextProcess(RingProcess nextProcess) {
        this.nextProcess = nextProcess;
    }

    public void startElection(int failedID, int numProcesses) {
        System.out.println("Process " + processId + " starts the election.");

        if (isLeader) {
            System.out.println("Process " + processId + " is already the leader.");
            return;
        }

        // Fixed: Using ArrayList to dynamically store active process IDs
        ArrayList<Integer> activeProcesses = new ArrayList<>();
        RingProcess currentProcess = this;
        
        // Add initiator to the list
        activeProcesses.add(currentProcess.processId);

        // Traverse the ring
        while (currentProcess.nextProcess != this) {
            if (currentProcess.nextProcess.processId != failedID) {
                activeProcesses.add(currentProcess.nextProcess.processId);
                System.out.println("Message passed to Process " + currentProcess.nextProcess.processId);
            } else {
                System.out.println("Process " + failedID + " is dead. Skipping...");
            }
            currentProcess = currentProcess.nextProcess;
        }

        // Find the highest ID in the collected list
        int max = Collections.max(activeProcesses);
        System.out.println("\nProcess " + max + " is elected as the new leader!");
    }
}