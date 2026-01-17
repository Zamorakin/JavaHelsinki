
import java.util.Scanner;

public class OddOrEven {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
     
        System.out.println("Give a number:");
        int num1 = Integer.valueOf(scan.nextLine());
        int rem = num1 % 2;

        // Modulo operator determines if the number is even or odd
        if (rem == 0) {
            System.out.println("Number " + num1 + " is even.");
        } else {
            System.out.println("Number " + num1 + " is odd.");
        }
    }
}

