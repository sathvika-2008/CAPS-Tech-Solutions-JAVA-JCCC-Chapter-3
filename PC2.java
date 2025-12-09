import java.util.Scanner;

/*
 * Purpose: A date is "magic" if (month × day) equals the two-digit year.
 * Input a month (1–12), day (1–31), and two-digit year (00–99).
 * Report whether the date is magic.
 */
public class PC2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // Input month
        System.out.print("Month (1-12): ");
        int m = in.nextInt();
        if (m < 1 || m > 12) {
            System.out.println("Error: Invalid month.");
            in.close();
            return;
        }

        // Input day
        System.out.print("Day (1-31): ");
        int d = in.nextInt();
        if (d < 1 || d > 31) {
            System.out.println("Error: Invalid day.");
            in.close();
            return;
        }

        // Input year
        System.out.print("Two-digit year (00-99): ");
        int yy = in.nextInt();
        if (yy < 0 || yy > 99) {
            System.out.println("Error: Invalid year.");
            in.close();
            return;
        }

        // PROCESS: compute product and compare
        int product = m * d;
        boolean magic = (product == yy);

        // OUTPUT
        if (magic) {
            System.out.println("Magic date");
        } else {
            System.out.println("Not a magic date");
        }

        in.close();
    }
}
