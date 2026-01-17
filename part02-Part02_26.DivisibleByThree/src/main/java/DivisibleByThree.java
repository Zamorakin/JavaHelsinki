
import java.util.Scanner;

public class DivisibleByThree {
    public static void main(String[] args) {
        divisibleByThreeInRange(5, 20); 
    }
    public static void divisibleByThreeInRange(int beginning, int ending) { 
       
        while (beginning <= ending) {
            if (beginning % 3 == 0) {
                System.out.println(beginning);
                
            }
            beginning++;
        }
    }
}
