import java.util.*;

public class Berkeley {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        int[] time = new int[n];
        int sum = 0;

        // Input times
        for (int i = 0; i < n; i++) {
            System.out.print("Enter time of process " + i + ": ");
            time[i] = sc.nextInt();

            sum += time[i];
        }

        // Calculate average time
        int avgTime = sum / n;

        System.out.println("\nSynchronized Time: " + avgTime);

        // Adjust clocks
        for (int i = 0; i < n; i++) {

            int adjustment = avgTime - time[i];

            System.out.println("\nProcess " + i);
            System.out.println("Old Time: " + time[i]);
            System.out.println("Adjustment: " + adjustment);

            time[i] = avgTime;

            System.out.println("Updated Time: " + time[i]);
        }

        sc.close();
    }
}