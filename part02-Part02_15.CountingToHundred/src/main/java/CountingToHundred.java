
import java.util.Scanner;

public class CountingToHundred {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int init = Integer.valueOf(scanner.nextLine());
        int base = 100;
        
        while (init <= base) {
            System.out.println(init);
            init++;
        }
    }
}
