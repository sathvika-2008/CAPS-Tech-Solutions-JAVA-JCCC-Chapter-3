import java.util.Scanner;

/*
 * Purpose: Compute a customer’s monthly Internet bill and show
 *          possible savings if switching to another package.
 * Packages:
 *   A: $9.95 for 10 hours, $2.00 per hour over 10
 *   B: $13.95 for 20 hours, $1.00 per hour over 20
 *   C: $19.95 unlimited
 * Input the package letter (A, B, or C) and the number of hours used.
 * Report the total amount due and any savings if switching packages.
 */

public class PC14 {
    public static void main(String[] args) {
        // INPUT SECTION
        Scanner in = new Scanner(System.in);

        System.out.print("Enter the package purchased (A, B, or C): ");
        char pkg = in.next().charAt(0); // read single character

        // Validate package letter
        if (!(pkg == 'A' || pkg == 'a' || pkg == 'B' || pkg == 'b' || pkg == 'C' || pkg == 'c')) {
            System.out.println("Invalid package selection.");
            in.close();
            return;
        }

        System.out.print("Enter the number of hours used: ");
        // Check if user entered a valid numeric value
        if (!in.hasNextDouble()) {
            System.out.println("Invalid input for hours.");
            in.close();
            return;
        }

        double hours = in.nextDouble();

        // Check for negative or unrealistic hours
        if (hours < 0) {
            System.out.println("Invalid input: hours cannot be negative.");
            in.close();
            return;
        }

        // PROCESSING SECTION
        double currentBill = 0.0;
        double costA, costB, costC;

        // Compute cost for Package A
        if (hours <= 10)
            costA = 9.95;
        else
            costA = 9.95 + (hours - 10) * 2.00;

        // Compute cost for Package B
        if (hours <= 20)
            costB = 13.95;
        else
            costB = 13.95 + (hours - 20) * 1.00;

        // Package C is flat rate
        costC = 19.95;

        // Determine user's current bill based on their package
        if (pkg == 'A' || pkg == 'a')
            currentBill = costA;
        else if (pkg == 'B' || pkg == 'b')
            currentBill = costB;
        else if (pkg == 'C' || pkg == 'c')
            currentBill = costC;

        // OUTPUT SECTION
        System.out.printf("Your current bill is $%.2f%n", currentBill);

        // Compare and show potential savings
        if (currentBill > costA)
            System.out.printf("You could save $%.2f by switching to Package A.%n", (currentBill - costA));
        if (currentBill > costB)
            System.out.printf("You could save $%.2f by switching to Package B.%n", (currentBill - costB));
        if (currentBill > costC)
            System.out.printf("You could save $%.2f by switching to Package C.%n", (currentBill - costC));

        // If no better plan exists
        if (!(currentBill > costA) && !(currentBill > costB) && !(currentBill > costC))
            System.out.println("You already have the best plan.");

        in.close();
    }
}
