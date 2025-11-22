import java.util.Scanner;



class Student {
    String name;
    int[] quizScores;

    // constructor
    public Student(String studentName, int[] scores) {
        this.name = studentName;
        this.quizScores = scores;
    }

    // calculate average
    public double computeAverage() {
        int sum = 0;
        for (int score : quizScores) {
            sum += score;
        }
        return sum / 3.0;
    }

    public void displayInfo() {
        System.out.println("\n----- Student Report -----");
        System.out.println("Name       : " + name);
        System.out.println("Quiz 1     : " + quizScores[0]);
        System.out.println("Quiz 2     : " + quizScores[1]);
        System.out.println("Quiz 3     : " + quizScores[2]);
        System.out.println("-------------------------");
        System.out.printf("Average    : %.2f / 100\n", computeAverage());
        System.out.println("-------------------------");
    }
}

public class StudentQuiz {  
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            System.out.println("=== Student Quiz Performance Evaluation ===\n");

            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            int[] marks = new int[3];

            System.out.println("\nEnter the 3 quiz scores (0-100):");
            for (int i = 0; i < 3; i++) {
                System.out.print("Quiz " + (i + 1) + " : ");
                marks[i] = sc.nextInt();

                if (marks[i] < 0 || marks[i] > 100) {
                    System.out.println("Bruh that's not a valid score. Setting to 0.");
                    marks[i] = 0;
                }
            }

            Student student = new Student(name, marks);
            student.displayInfo();

            System.out.println("All done. See ya!");
        }
        // Scanner closes automatically here
    }
}