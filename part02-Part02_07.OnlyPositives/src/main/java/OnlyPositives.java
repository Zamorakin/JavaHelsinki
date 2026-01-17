
import java.util.Scanner;

public class OnlyPositives {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        while (true) {
            System.out.println("Give a number: ");
            int int1 = Integer.valueOf(scanner.nextLine());

            if (int1 > 0) {
                double dou1 = Math.pow(int1, 2);
                System.out.println(dou1);
            } else if (int1 < 0) {
                System.out.println("Unsuitable number!");
                continue;  // Skip the rest of the loop and ask for input again
            } else {
                break;  // Exit the loop if the number is 0
            }
        }
    }
}
