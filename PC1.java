import java.util.Scanner;

//Purpose: Map an integer in [1,...10] to its Roman numeral equivalent
//Inputs: Integer n (1-10)
//Outputs: Roman numeral equivalent of n or "Invalid input" if n is out of range

public class PC1 {
    public static void main(String[] args) {
        //Input - read a number from the user
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter an integer between 1 and 10: ");

        //Check if the input is an integer
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input");
            scanner.close();
            return;
        }

        int n = scanner.nextInt();
        String roman;

        //Process - map the integer to its Roman numeral equivalent
        switch (n) {
            case 1:  roman = "I";   
            break;
            case 2:  roman = "II";  
            break;
            case 3:  roman = "III"; 
            break;
            case 4:  roman = "IV";  
            break;
            case 5:  roman = "V";   
            break;
            case 6:  roman = "VI";  
            break;
            case 7:  roman = "VII"; 
            break;
            case 8:  roman = "VIII";
            break;
            case 9:  roman = "IX";  
            break;
            case 10: roman = "X";   
            break;
            default:
                roman = "Invalid input";
                break;
        }

        //Output
        System.out.println("Roman numeral: " + roman);
        scanner.close();
    }
}
