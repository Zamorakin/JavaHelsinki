
import java.util.Scanner;

public class Positivity {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Give a number: ");
        int int1 = Integer.valueOf(scan.nextLine());

        if (int1 >= 1) {
            System.out.println("That number is positive.");
        } else if (int1 <= 0) {
            System.out.println("That number is not positive.");
        }
    }
}
