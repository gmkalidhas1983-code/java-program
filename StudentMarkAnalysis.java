
import java.util.Scanner;

public class StudentMarkAnalysis {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n, total = 0;
        double avg;

        System.out.print("Enter number of subjects: ");
        n = sc.nextInt();

        int marks[] = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter mark for Subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
            total += marks[i];
        }

        avg = (double) total / n;

        
        System.out.println("\n----- STUDENT MARK ANALYSIS -----");

        for (int i = 0; i < n; i++) {
            System.out.println("Subject " + (i + 1) + ": " + marks[i]);
        }

        System.out.println("Total Marks: " + total);
        System.out.println("Average Marks: " + avg);

       
        int highest = marks[0];
        int lowest = marks[0];

        for (int i = 1; i < n; i++) {
            if (marks[i] > highest)
                highest = marks[i];

            if (marks[i] < lowest)
                lowest = marks[i];
        }

        System.out.println("Highest Mark: " + highest);
        System.out.println("Lowest Mark: " + lowest);

        if (avg >= 50)
            System.out.println("Result: PASS");
        else
            System.out.println("Result: FAIL");

        sc.close();
    }
}
