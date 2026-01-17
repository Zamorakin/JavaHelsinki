
import java.util.Scanner;

public class Cubes {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("end")) {
                break;
            }
            int scan = Integer.valueOf(input);
            int cubed = scan * scan * scan;
            System.out.println(cubed);
        }
    }
}
