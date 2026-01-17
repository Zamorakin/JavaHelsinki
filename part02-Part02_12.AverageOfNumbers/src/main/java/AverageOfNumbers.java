
import java.util.Scanner;

public class AverageOfNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int numOf = 0;
        int ints2 = 0;

        while (true) {
            System.out.println("Give a number: ");  // Move this inside the loop
            int input = Integer.valueOf(scanner.nextLine());

            if (input == 0) {
                double avg = (double)ints2 / numOf;
                System.out.println("Average of the numbers: " + avg);
                //System.out.println("Number of numbers: " + numOf);
                //System.out.println("Sum of the numbers: " + ints2);
                break;
            }

            if (input > 0) {
                numOf = numOf + 1;
                ints2 = ints2 + input;
            }

            if (input < 0) {
                ints2 = ints2 + input;
                numOf = numOf + 1;
            }
        }
    }
}