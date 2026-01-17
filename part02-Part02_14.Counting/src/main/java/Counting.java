
import java.util.Scanner;

public class Counting {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int int1 = 0;
        int input = Integer.valueOf(scanner.nextLine());

        while (input >= int1) {
            System.out.println(int1);
            int1++;
        }
    }
}
