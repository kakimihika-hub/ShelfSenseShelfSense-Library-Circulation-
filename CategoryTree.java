
public class CategoryTree {

    // Create a category
    static class Category {

        String name;
        int books;

        Category left;
        Category right;

        Category(String name, int books) {
            this.name = name;
            this.books = books;
        }
    }

    // Recursive method to calculate total books
    public static int calculateTotal(Category category) {

        // If category does not exist
        if (category == null) {
            return 0;
        }

        // Calculate books in left and right categories
        int leftTotal = calculateTotal(category.left);
        int rightTotal = calculateTotal(category.right);

        // Add current category and its subcategories
        return category.books + leftTotal + rightTotal;
    }

    public static void displayResults() {

        // Create the category tree
        Category cse = new Category("CSE", 120);
        Category ai = new Category("AI", 45);
        Category systems = new Category("Systems", 60);
        Category ml = new Category("ML", 30);

        // Connect the categories
        cse.left = ai;
        cse.right = systems;
        ai.left = ml;

        // Calculate total books
        int total = calculateTotal(cse);

        // Display results
        System.out.println("\n===== CATEGORY TREE =====");

        System.out.println("CSE Books: 120");
        System.out.println("AI Books: 45");
        System.out.println("ML Books: 30");
        System.out.println("Systems Books: 60");

        System.out.println("Total Books: " + total);
    }
}
