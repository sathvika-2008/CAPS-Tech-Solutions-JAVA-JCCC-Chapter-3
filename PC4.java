import java.util.Scanner;


// Purpose: Average three test scores and report the corresponding letter grade.
// Inputs : Three numeric scores
// Output : Average (2-dp) and letter grade per standard 90/80/70/60 cutoffs
 
public class PC4 {
    public static void main(String[] args) {
        // ----- INPUT: three numeric scores
        Scanner in = new Scanner(System.in);
        System.out.print("Enter score 1: ");
        double s1 = in.nextDouble();
        System.out.print("Enter score 2: ");
        double s2 = in.nextDouble();
        System.out.print("Enter score 3: ");
        double s3 = in.nextDouble();

        // ----- PROCESS: compute arithmetic mean, determine letter grade range
        double avg = (s1 + s2 + s3) / 3.0;
        char grade;
        if (avg >= 90) {
            grade = 'A';
        } else if (avg >= 80) {
            grade = 'B';
        } else if (avg >= 70) {
            grade = 'C';
        } else if (avg >= 60) {
            grade = 'D';
        } else {
            grade = 'F';
        }

        // ----- OUTPUT: show average and corresponding letter
        System.out.printf("Average: %.2f, Grade: %c%n", avg, grade);
        in.close();
    }
}