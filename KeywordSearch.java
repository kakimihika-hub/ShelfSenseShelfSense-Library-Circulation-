
public class KeywordSearch {

    // Create the LPS array
    public static int[] createLPS(String pattern) {

        int[] lps = new int[pattern.length()];

        int length = 0;
        int i = 1;

        while (i < pattern.length()) {

            if (pattern.charAt(i) == pattern.charAt(length)) {

                length++;
                lps[i] = length;
                i++;

            } else {

                if (length != 0) {

                    length = lps[length - 1];

                } else {

                    lps[i] = 0;
                    i++;
                }
            }
        }

        return lps;
    }

    // Search for the keyword using KMP
    public static int countOccurrences(String text, String pattern) {

        int[] lps = createLPS(pattern);

        int i = 0;
        int j = 0;
        int count = 0;

        while (i < text.length()) {

            if (text.charAt(i) == pattern.charAt(j)) {

                i++;
                j++;
            }

            if (j == pattern.length()) {

                count++;

                j = lps[j - 1];

            } else if (i < text.length()
                    && text.charAt(i) != pattern.charAt(j)) {

                if (j != 0) {

                    j = lps[j - 1];

                } else {

                    i++;
                }
            }
        }

        return count;
    }

    public static void displayResults() {

        String text = "data structures; data science; big data analytics";

        String keyword = "data";

        int result = countOccurrences(text, keyword);

        System.out.println("\n===== KEYWORD SEARCH =====");

        System.out.println("Text: " + text);
        System.out.println("Keyword: " + keyword);
        System.out.println("Number of matches: " + result);
    }
}
