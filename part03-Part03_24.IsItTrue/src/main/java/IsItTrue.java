
import java.util.Scanner;

public class IsItTrue {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Give a string: ");
        String tru = scanner.nextLine();
        String a = "true";

        while (tru.equals(a)) {
            System.out.println("You got it right!");
            break;
        } if (!tru.equals(a)) {
            System.out.println("Try again!");
        }
    }
}
