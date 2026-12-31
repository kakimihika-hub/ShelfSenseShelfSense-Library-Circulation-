
public class BookCounter {

    public static void displayResults() {

        // Book IDs in the library
        int[] bookIds = {1450, 2210, 1450, 3999, 2210, 1450};

        // Array to count book IDs
        int[] count = new int[10000];

        int distinct = 0;
        int repeats = 0;
        int firstRepeat = -1;

        // Count the book IDs
        for (int i = 0; i < bookIds.length; i++) {

            int id = bookIds[i];

            if (count[id] == 0) {
                distinct++;
            } else {
                repeats++;

                if (firstRepeat == -1) {
                    firstRepeat = id;
                }
            }

            count[id]++;
        }

        // Display the results
        System.out.println("\n===== BOOK COUNTER =====");

        System.out.println("Total book entries: " + bookIds.length);
        System.out.println("Repeated entries: " + repeats);
        System.out.println("Distinct books: " + distinct);
        System.out.println("First repeated book ID: " + firstRepeat);
    }
}
