
import java.util.Scanner;

public class Factorial {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Give a number: ");
        int a = Integer.valueOf(scanner.nextLine());
        int b = 0;
        int sum = 1;
        while(a > b) { 
            b++;
            sum *= b; 
            
        }
        System.out.println("Factorial: " + sum);
    }
}