import java.util.Scanner;

/*
 * Purpose: Compute the monthly Internet bill based on the selected package
 *          and hours used.
 * Packages:
 *   A: $9.95 for 10 hours; $2.00 per additional hour
 *   B: $14.95 for 20 hours; $1.00 per additional hour
 *   C: $19.95 for unlimited hours
 * Input the package letter (A, B, or C) and the number of hours used.
 * Report the total amount due.
 */

public class PC13 {
    public static void main(String[] args) {
        // INPUT SECTION
        Scanner in = new Scanner(System.in);

        System.out.print("Enter the package purchased (A, B, or C): ");
        char pkg = in.next().charAt(0); // read single character

        // Validate package input
        if (!(pkg == 'A' || pkg == 'a' || pkg == 'B' || pkg == 'b' || pkg == 'C' || pkg == 'c')) {
            System.out.println("Invalid package selection.");
            in.close();
            return; // stop the program
        }

        System.out.print("Enter the number of hours used: ");
        // Check if the input is actually a number
        if (!in.hasNextDouble()) {
            System.out.println("Invalid input for hours.");
            in.close();
            return;
        }

        double hours = in.nextDouble();

        // Validate that hours are not negative
        if (hours < 0) {
            System.out.println("Invalid input: hours cannot be negative.");
            in.close();
            return;
        }

        // PROCESSING SECTION
        double bill = 0.0;  // store total amount to pay

        if (pkg == 'A' || pkg == 'a') {
            if (hours <= 10)
                bill = 9.95;
            else
                bill = 9.95 + (hours - 10) * 2.00;
        } 
        else if (pkg == 'B' || pkg == 'b') {
            if (hours <= 20)
                bill = 13.95;
            else
                bill = 13.95 + (hours - 20) * 1.00;
        } 
        else if (pkg == 'C' || pkg == 'c') {
            bill = 19.95;
        }

        // OUTPUT SECTION
        System.out.printf("Your total bill is $%.2f%n", bill);

        in.close();
    }
}
