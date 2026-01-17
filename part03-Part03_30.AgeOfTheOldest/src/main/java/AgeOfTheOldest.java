
import java.util.Scanner;
import java.util.ArrayList;

public class AgeOfTheOldest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int comp = -1;
        int oldest = 0;
        String oldestName = "";
        while (true) {
            String input = scanner.nextLine();
            if (input.equals("")) {
                break;
            }

            String[] parts = input.split(",");

            if (oldest < Integer.valueOf(parts[1])) {//starts the loop, then if oldest is < the new number, sets it.
                oldestName = parts[0];
                oldest = Integer.valueOf(parts[1]);
            }
        }
        System.out.println("Age of the oldest: " + oldest);
    }
}


