import java.util.Scanner;

public class BankersAlgorithm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input number of processes and resources
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();
        System.out.print("Enter number of resources: ");
        int m = sc.nextInt();

        int[][] max = new int[n][m];
        int[][] alloc = new int[n][m];
        int[][] need = new int[n][m];
        int[] avail = new int[m];

        // Input MAX matrix
        System.out.println("Enter MAX matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                max[i][j] = sc.nextInt();
            }
        }

        // Input Allocation matrix
        System.out.println("Enter Allocation matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                alloc[i][j] = sc.nextInt();
            }
        }

        // Input Available resources
        System.out.println("Enter Available resources:");
        for (int j = 0; j < m; j++) {
            avail[j] = sc.nextInt();
        }

        // Calculate Need matrix = Max - Alloc
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                need[i][j] = max[i][j] - alloc[i][j];
            }
        }

        // Safety algorithm
        boolean[] finish = new boolean[n];
        int[] safeSeq = new int[n];
        int[] work = avail.clone();
        int count = 0;

        while (count < n) {
            boolean found = false;
            for (int i = 0; i < n; i++) {
                if (!finish[i]) {
                    int j;
                    for (j = 0; j < m; j++) {
                        if (need[i][j] > work[j])
                            break;
                    }
                    if (j == m) {
                        for (int k = 0; k < m; k++) {
                            work[k] += alloc[i][k];
                        }
                        safeSeq[count++] = i;
                        finish[i] = true;
                        found = true;
                    }
                }
            }
            if (!found)
                break;
        }

        // Output result
        if (count == n) {
            System.out.println("System is in a SAFE STATE.");
            System.out.print("Safe sequence: ");
            for (int i = 0; i < n; i++) {
                System.out.print("P" + safeSeq[i] + " ");
            }
        } else {
            System.out.println("System is in an UNSAFE STATE (Deadlock may occur).");
        }
    }
}
