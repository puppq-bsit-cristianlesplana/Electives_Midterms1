import java.util.Scanner;

// One file only - Product Weekly Sales Summary
class Product {
    String productName;
    double[] sales;  // 4 weeks

    public Product(String name, double[] weeklySales) {
        this.productName = name;
        this.sales = weeklySales;
    }

    public double totalSales() {
        double total = 0;
        for (double s : sales) total += s;
        return total;
    }

    public void displayInfo() {
        System.out.println("\n===== Product Sales Summary =====");
        System.out.println("Product: " + productName);
        for (int i = 0; i < 4; i++) {
            System.out.printf("Week %d  : $%.2f\n", i + 1, sales[i]);
        }
        System.out.println("--------------------------------");
        System.out.printf("TOTAL   : $%.2f\n", totalSales());
        System.out.println("================================\n");
    }
}

public class ProductWeeklySales {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("=== Weekly Sales Tracker ===\n");

            System.out.print("Enter product name: ");
            String name = sc.nextLine();

            double[] sales = new double[4];
            System.out.println("\nEnter sales for 4 weeks:");
            for (int i = 0; i < 4; i++) {
                System.out.print("Week " + (i + 1) + " → $");
                sales[i] = sc.nextDouble();
                if (sales[i] < 0) {
                    System.out.println("  → Negative? Setting to 0. Don't scam me.");
                    sales[i] = 0;
                }
            }

            Product p = new Product(name, sales);
            p.displayInfo();

            System.out.println("Report generated. Boss will be happy!");
        }
    }
}