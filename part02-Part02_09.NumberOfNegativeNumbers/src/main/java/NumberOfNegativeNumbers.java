
import java.util.Scanner;

public class NumberOfNegativeNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int ints = 0;
        
        while(true){
            System.out.println("Give a number: ");
            int int1 = Integer.valueOf(scanner.nextLine());
            //so how this should work is probably =< 0 then ones + 1
            
            if (int1 == 0) {
                break; 
            }
            if (int1 < 0) {
                ints = ints + 1; 
            }
        }
        System.out.println("Number of negative numbers: " + ints);
    }
}
 
