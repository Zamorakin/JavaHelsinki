
import java.util.Scanner;

public class AverageOfPositiveNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numOf = 0; // Count of positive numbers
        int ints2 = 0; // Sum of positive numbers

        while (true) {
            System.out.println("Give a number: ");
            int input = Integer.valueOf(scanner.nextLine());

            if (input == 0) {
                // If no positive numbers were entered, display the error message.
                if (numOf == 0) {
                    System.out.println("Cannot calculate the average");
                } else {
                    double avg = (double) ints2 / numOf;
                    System.out.println("Average of the numbers: " + avg);
                }
                break;
            }

            // Count only positive numbers for the average
            if (input > 0) {
                numOf = numOf + 1;
                ints2 = ints2 + input;
            }
        }
    }
}
