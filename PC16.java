import java.util.Scanner;

//Program: PC3_16_BookClubPoints
//Purpose: Award points based on books purchased this month per the given table.
//          0->0, 1->5, 2->15, 3->30, >=4->60
//Inputs : Number of books (int)
//Output : Points awarded (int)

public class PC16 {
    public static void main(String[] args) {
        // INPUT: number of books purchased
        Scanner in = new Scanner(System.in);
        System.out.print("Number of books purchased this month: ");

        // Validate that input is an integer
        if (!in.hasNextInt()) {
            System.out.println("Invalid input. Please enter a whole number.");
            in.close();
            return; // stop program
        }

        int books = in.nextInt();

        // Validate that number of books is not negative
        if (books < 0) {
            System.out.println("Invalid input. Number of books cannot be negative.");
            in.close();
            return; // stop program
        }

        // PROCESS: determine points from the given table
        int points;
        if (books == 0) {
            points = 0;
        } else if (books == 1) {
            points = 5;
        } else if (books == 2) {
            points = 15;
        } else if (books == 3) {
            points = 30;
        } else {
            points = 60; // for 4 or more books
        }

        // OUTPUT: display awarded points
        System.out.println("Points awarded: " + points);

        in.close();
    }
}
