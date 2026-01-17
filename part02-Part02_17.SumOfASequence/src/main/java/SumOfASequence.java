
import java.util.Scanner;

public class SumOfASequence {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Last number?");
        int n = Integer.valueOf(scanner.nextLine());
        int m = 3;
        int o = 6;
        while (n > m) {
            m++;
            o += m;

        }
        System.out.println("The sum is " + o);
    }

}
