import java.util.Scanner;

//Purpose: Convert a total seconds value into the largest applicable time unit.
//Inputs : Total seconds (long)
//Output : Equivalent in days, hours, minutes, or seconds (largest appropriate unit)

public class PC6 {
    public static void main(String[] args) {
        // CONSTANTS: unit sizes in seconds
        final int SECONDS_PER_MIN = 60;
        final int SECONDS_PER_HOUR = 3600;
        final int SECONDS_PER_DAY = 86400;

        // INPUT: total seconds
        Scanner in = new Scanner(System.in);
        System.out.print("Enter total seconds: ");
        long sec = in.nextLong();

        // VALIDATION: check for negative input
        if (sec < 0) {
            System.out.println("Invalid input: seconds cannot be negative.");
            in.close();
            return;
        }

        // PROCESS + OUTPUT: choose the largest unit that applies and display
        if (sec >= SECONDS_PER_DAY) {
            System.out.printf("%d seconds = %.2f days%n", sec, sec / (double) SECONDS_PER_DAY);
        } else if (sec >= SECONDS_PER_HOUR) {
            System.out.printf("%d seconds = %.2f hours%n", sec, sec / (double) SECONDS_PER_HOUR);
        } else if (sec >= SECONDS_PER_MIN) {
            System.out.printf("%d seconds = %.2f minutes%n", sec, sec / (double) SECONDS_PER_MIN);
        } else {
            System.out.printf("%d seconds%n", sec);
        }

        in.close();
    }
}
