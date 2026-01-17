
import java.util.Scanner;

public class SumOfNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numof = 0;
        int ints2 = 0;

        while (true) {
            System.out.println("Give a number: ");
            int input = Integer.valueOf(scanner.nextLine());

            if (input == 0) {
                System.out.println("Sum of the numbers: " + ints2);
                System.out.println("The sum total is: " + numof);
                break;
            }

            if (input > 0) {
                numof = numof + 1;
                ints2 = ints2 + input;
            }

            if (input < 0) {
                ints2 = ints2 + input;
                numof = numof + 1;
            }
        }
    }
}

