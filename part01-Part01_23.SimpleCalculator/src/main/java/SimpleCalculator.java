
import java.util.Scanner;

public class SimpleCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Give the first number:");
        int first = Integer.valueOf(scanner.nextLine());
        System.out.println("Give the second number:");
        int second = Integer.valueOf(scanner.nextLine());
        int sum = first + second;
        int sumTra = first - second; 
        int mul = (first * second);
        double first1 = first;
        double second1 = second; 
        double div = (first1 / second1);
        System.out.println(first + " + " + second + " = " + sum);
        System.out.println(first + " - " + second + " = " + sumTra);
        System.out.println(first + " * " + second + " = " + mul);
        System.out.println(first + " / " + second + " = " + div);

    }
}
