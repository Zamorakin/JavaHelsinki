
import java.util.Scanner;

public class SumOfASequenceTheSequel {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("First number?");
        int a = Integer.valueOf(scanner.nextLine());
        System.out.println("Last number?");
        int b = Integer.valueOf(scanner.nextLine());
        int sum = a; //starting point, see sumofsq for guidance, need to add THE first number. 

        while (a < b) {
            a++;//adds +1 to inputted value, while sum stores that value and adds more. 
            sum += a;

        }
        System.out.println("The sum is: " + sum);
    }

}
