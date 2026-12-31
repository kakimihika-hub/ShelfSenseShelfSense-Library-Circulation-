
public class IssueTracker {

    public static void displayResults() {

        // Total number of days
        int days = 8;

        // Issue records: start day, end day, number of books
        int[][] issues = {
            {0, 3, 1},
            {2, 6, 1},
            {5, 7, 1},
            {1, 1, 1}
        };

        // Difference array
        int[] diff = new int[days + 1];

        // Process each issue record
        for (int i = 0; i < issues.length; i++) {

            int start = issues[i][0];
            int end = issues[i][1];
            int count = issues[i][2];

            diff[start] += count;
            diff[end + 1] -= count;
        }

        // Calculate daily issue counts
        int[] result = new int[days];

        int current = 0;

        for (int i = 0; i < days; i++) {

            current = current + diff[i];

            result[i] = current;
        }

        // Display results
        System.out.println("\n===== ISSUE TRACKER =====");

        for (int i = 0; i < days; i++) {

            System.out.println(
                "Day " + i + ": " + result[i] + " books issued"
            );
        }
    }
}

