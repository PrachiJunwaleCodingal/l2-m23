
import java.util.Scanner;

public class acp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a year: ");
        int year = scanner.nextInt();

        // Check leap year conditions using the ternary operator
        String result = ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) 
                        ? "Leap Year" 
                        : "Not a Leap Year";

        System.out.println(year + " is a " + result);

        scanner.close();
    }
}


