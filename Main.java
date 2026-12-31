
public class Main {

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("       WELCOME TO SHELFSENSE");
        System.out.println("================================");

        System.out.println("Library Circulation Management System");
        System.out.println("Project developed using Java and DSA");

        System.out.println("--------------------------------");
        System.out.println("ShelfSense is running successfully!");
        System.out.println("--------------------------------");

        // Calling the BookCounter module
        BookCounter.displayResults();
        CategoryTree.displayResults();
        IssueTracker.displayResults();
        KeywordSearch.displayResults();
        BookSearch.displayResults();
        ReturnQueue.displayResults();
        
    }
}
