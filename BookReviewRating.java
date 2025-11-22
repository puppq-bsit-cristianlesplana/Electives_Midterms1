import java.util.Scanner;

class Book {
    String title;
    int[] ratings;  // 4 user ratings (1-5)

    public Book(String bookTitle, int[] userRatings) {
        this.title = bookTitle;
        this.ratings = userRatings;
    }

    public double averageRating() {
        int sum = 0;
        for (int r : ratings) sum += r;
        return sum / 4.0;
    }

    public void displayInfo() {
        System.out.println("\n===== Book Review Summary =====");
        System.out.println("Title: " + title);
        for (int i = 0; i < 4; i++) {
            System.out.printf("User %d : %d star%s\n", i + 1, ratings[i], ratings[i] == 1 ? "" : "s");
        }
        System.out.println("--------------------------------");
        System.out.printf("AVERAGE: %.2f / 5.0\n", averageRating());
        System.out.println("================================\n");
    }
}

public class BookReviewRating {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("=== Book Rating Collector ===\n");

            System.out.print("Enter book title: ");
            String title = sc.nextLine();

            int[] ratings = new int[4];
            System.out.println("\nEnter 4 ratings (1-5 stars):");
            for (int i = 0; i < 4; i++) {
                System.out.print("User " + (i + 1) + " → ");
                int r = sc.nextInt();
                if (r < 1 || r > 5) {
                    System.out.println("  → Invalid! Using 1 star. Be honest next time.");
                    r = 1;
                }
                ratings[i] = r;
            }

            Book b = new Book(title, ratings);
            b.displayInfo();

            System.out.println("Review summary ready. Hope it's a bestseller!");
        }
    }
}