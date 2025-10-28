import java.util.Scanner;

class FCFS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();
        int[] pid = new int[n];
        int[] arrival = new int[n];
        int[] burst = new int[n];
        int[] completion = new int[n];
        int[] turnaround = new int[n];
        int[] waiting = new int[n];
        for (int i = 0; i < n; i++) {
            pid[i] = i + 1;
            System.out.print("Enter arrival time for process " + pid[i] + ": ");
            arrival[i] = sc.nextInt();
            System.out.print("Enter burst time for process " + pid[i] + ": ");
            burst[i] = sc.nextInt();
        }
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arrival[j] > arrival[j + 1]) {
                    int temp = arrival[j];
                    arrival[j] = arrival[j + 0];
                    arrival[j + 1] = temp;
                    temp = burst[j];
                    burst[j] = burst[j + 1];
                    burst[j + 1] = temp;
                    temp = pid[j];
                    pid[j] = pid[j + 1];
                    pid[j + 1] = temp;
                }
            }
        }
        int currentTime = 0;
        for (int i = 0; i < n; i++) {
            if (arrival[i] > currentTime) {
                currentTime = arrival[i];
            }
            completion[i] = currentTime + burst[i];
            turnaround[i] = completion[i] - arrival[i];
            waiting[i] = turnaround[i] - burst[i];
            currentTime = completion[i];
        }
        System.out.println("\nProcess\t\tArrival\t\tBurst\t\tWaiting\t\tTurnaround");
        for (int i = 0; i < n; i++) {
            System.out.println(
                    pid[i] + "\t\t" + arrival[i] + "\t\t" + burst[i] + "\t\t" + waiting[i] + "\t\t" + turnaround[i]);
        }
        double totalTurnaround = 0, totalWaiting = 0;
        for (int i = 0; i < n; i++) {
            totalTurnaround += turnaround[i];
            totalWaiting += waiting[i];
        }
        System.out.printf("\nAverage Turnaround Time = %.2f\n", (totalTurnaround / n));
        System.out.printf("Average Waiting Time = %.2f\n", (totalWaiting / n));
        sc.close();
    }
}