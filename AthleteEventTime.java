import java.util.Scanner;

class Athlete {
    String athleteName;
    double[] times;  // 5 event times in seconds

    public Athlete(String name, double[] eventTimes) {
        this.athleteName = name;
        this.times = eventTimes;
    }

    public double bestTime() {
        double best = times[0];
        for (double t : times) {
            if (t < best) best = t;
        }
        return best;
    }

    public void displayInfo() {
        System.out.println("\n===== Athlete Performance =====");
        System.out.println("Athlete: " + athleteName);
        for (int i = 0; i < 5; i++) {
            System.out.printf("Event %d : %.2f sec\n", i + 1, times[i]);
        }
        System.out.println("--------------------------------");
        System.out.printf("BEST TIME: %.2f sec\n", bestTime());
        System.out.println("================================\n");
    }
}

public class AthleteEventTime {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("=== Athlete Time Analyzer ===\n");

            System.out.print("Enter athlete name: ");
            String name = sc.nextLine();

            double[] times = new double[5];
            System.out.println("\nEnter 5 event times (in seconds):");
            for (int i = 0; i < 5; i++) {
                System.out.print("Event " + (i + 1) + " → ");
                times[i] = sc.nextDouble();
                if (times[i] <= 0) {
                    System.out.println("  → Invalid time. Setting to 999.99");
                    times[i] = 999.99;
                }
            }

            Athlete a = new Athlete(name, times);
            a.displayInfo();

            System.out.println("Analysis complete. Go win that medal!");
        }
    }
}