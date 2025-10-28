package Disk_Scheduling;

// Java program to demonstrate
// FCFS Disk Scheduling algorithm
public class FCFS {
    static int size = 7;

    static void FCFS(int arr[], int head) {
        int seek_count = 0;
        int distance, cur_track;

        for (int i = 0; i < size; i++) {
            cur_track = arr[i];

            // calculate absolute distance
            distance = Math.abs(cur_track - head);

            // increase the total count
            seek_count += distance;

            // accessed track is now new head
            head = cur_track;
        }

        System.out.println("Total number of " +
                "seek operations = " +
                seek_count);

        // Seek sequence would be the same
        // as request array sequence
        System.out.println("Seek Sequence is");

        for (int i = 0; i < size; i++) {
            System.out.println(arr[i]);
        }
    }

    // Driver code
    public static void main(String[] args) {
        // request array
        int arr[] = { 76, 124, 17, 269, 201, 29, 137 };
        int head = 76;

        FCFS(arr, head);
    }
}