
import java.util.ArrayList;
import java.util.Scanner;

public class IndexOf {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<Integer> list = new ArrayList<>();
        while (true) {
            int input = Integer.valueOf(scanner.nextLine());
            if (input == -1) {
                break;
            }

            list.add(input);
        }

        System.out.println("Search for?");
        int num = Integer.valueOf(scanner.nextLine()); //number searched for
        //list location

        for (int i = 0; i < list.size(); i++) {
            int eq = list.get(i);
           
            if (eq == num) {
                System.out.println(eq + " is at index " + i);
               
            }
        }
    }
}
