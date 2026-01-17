
import java.util.Scanner;

public class AreWeThereYet {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Give a number:");
            int int1 = Integer.valueOf(scanner.nextLine());

            if (int1 == 4) {
                break;
            }
        }
    }
}
