
import java.util.Scanner;

public class Orwell {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Give me a number:");
        int int1 = Integer.valueOf(scan.nextLine());
        if (int1 == 1984) {
            System.out.println("Orwell.");
        }
    }
}
