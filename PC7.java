import java.util.Scanner;

 //Purpose: Read three names and print them in ascending alphabetical order (case-insensitive).
 //Inputs : Three lines (names)
 //Output : Names printed from A-Z
 
public class PC7 {
    public static void main(String[] args) {
        //INPUT: three names as lines of text
        Scanner in = new Scanner(System.in);
        System.out.print("Enter name 1: ");
        String n1 = in.nextLine();
        System.out.print("Enter name 2: ");
        String n2 = in.nextLine();
        System.out.print("Enter name 3: ");
        String n3 = in.nextLine();

        //PROCESS: sort three variables using pairwise comparisons and swaps
        String first = n1, second = n2, third = n3;

        //Ensure first <= second
        if (first.compareTo(second) > 0) {
            String tmp = first; first = second; second = tmp;
        }
        //Ensure second <= third
        if (second.compareTo(third) > 0) {
            String tmp = second; second = third; third = tmp;
        }
        //Re-check first <= second after the previous swap
        if (first.compareTo(second) > 0) {
            String tmp = first; first = second; second = tmp;
        }

        //OUTPUT: print in ascending order
        System.out.println("Sorted:");
        System.out.println(first);
        System.out.println(second);
        System.out.println(third);

        in.close();
    }
}