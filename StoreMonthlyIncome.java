import java.util.Scanner;

class Store {
    String storeName;
    double[] income;  // 6 months

    public Store(String name, double[] monthlyIncome) {
        this.storeName = name;
        this.income = monthlyIncome;
    }

    public double totalIncome() {
        double total = 0;
        for (double m : income) total += m;
        return total;
    }

    public void displayInfo() {
        System.out.println("\n===== Store Income Report (6 Months) =====");
        System.out.println("Store: " + storeName);
        String[] months = {"Jan", "Feb", "Mar", "Apr", "May", "Jun"};
        for (int i = 0; i < 6; i++) {
            System.out.printf("%s     : $%,.2f\n", months[i], income[i]);
        }
        System.out.println("----------------------------------------");
        System.out.printf("TOTAL   : $%,.2f\n", totalIncome());
        System.out.println("==========================================\n");
    }
}

public class StoreMonthlyIncome {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("=== Store Monthly Income Tracker ===\n");

            System.out.print("Enter store name: ");
            String name = sc.nextLine();

            double[] income = new double[6];
            System.out.println("\nEnter income for 6 months:");
            String[] months = {"January", "February", "March", "April", "May", "June"};
            for (int i = 0; i < 6; i++) {
                System.out.print(months[i] + " → $");
                income[i] = sc.nextDouble();
                if (income[i] < 0) {
                    System.out.println("  → Can't be negative. Setting to 0.");
                    income[i] = 0;
                }
            }

            Store s = new Store(name, income);
            s.displayInfo();

            System.out.println("Financial report done. Time for coffee.");
        }
    }
}