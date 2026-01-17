
import java.util.Scanner;

public class NumberOfStrings {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numOf = 0;

        while (true) {
            String input = scanner.nextLine();
            numOf++;
            if (input.equalsIgnoreCase("end")) {
                break;
            }
        }
        numOf--;
        System.out.println(numOf);
    }
}
