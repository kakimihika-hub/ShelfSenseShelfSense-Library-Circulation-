
public class BookSearch {

    // Binary search method
    public static int binarySearch(int[] books, int target) {

        int low = 0;
        int high = books.length - 1;

        while (low <= high) {

            int mid = (low + high) / 2;

            if (books[mid] == target) {

                return mid;

            } else if (books[mid] < target) {

                low = mid + 1;

            } else {

                high = mid - 1;
            }
        }

        return -1;
    }

    public static void displayResults() {

        // Sorted book IDs
        int[] books = {
            1002, 1450, 2210, 3999, 4417, 5120, 7004
        };

        // Book ID to search
        int target = 4417;

        // Call binary search
        int result = binarySearch(books, target);

        System.out.println("\n===== BOOK SEARCH =====");

        System.out.println("Searching for book ID: " + target);

        if (result != -1) {

            System.out.println("Book found!");
            System.out.println("Position (index): " + result);

        } else {

            System.out.println("Book not found!");
        }
    }
}
