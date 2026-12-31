
public class ReturnQueue {

    public static void displayResults() {

        // Number of students arriving at each minute
        int[] arrivals = {2, 1, 0, 2, 1, 1, 0, 0};

        // Each student takes 2 minutes
        int serviceTime = 2;

        // Calculate total number of students
        int totalStudents = 0;

        for (int i = 0; i < arrivals.length; i++) {
            totalStudents += arrivals[i];
        }

        // Create a queue to store arrival times
        int[] queue = new int[totalStudents];

        int front = 0;
        int rear = 0;

        // Add students to the queue in arrival order
        for (int minute = 0; minute < arrivals.length; minute++) {

            for (int j = 0; j < arrivals[minute]; j++) {

                queue[rear] = minute;
                rear++;
            }
        }

        // Process students one by one
        int currentTime = 0;
        int totalWait = 0;
        int longestWait = 0;
        int served = 0;

        while (front < rear) {

            // Remove the first student from the queue
            int arrivalTime = queue[front];
            front++;

            // Start service when the counter is available
            if (currentTime < arrivalTime) {
                currentTime = arrivalTime;
            }

            // Calculate waiting time
            int waitingTime = currentTime - arrivalTime;

            totalWait += waitingTime;

            if (waitingTime > longestWait) {
                longestWait = waitingTime;
            }

            // Serve the student
            served++;

            currentTime += serviceTime;
        }

        // Display results
        System.out.println("\n===== RETURN QUEUE =====");

        System.out.println("Total students: " + totalStudents);
        System.out.println("Students served: " + served);
        System.out.println("Total waiting time: " + totalWait + " minutes");
        System.out.println("Longest waiting time: " + longestWait + " minutes");
    }
}

