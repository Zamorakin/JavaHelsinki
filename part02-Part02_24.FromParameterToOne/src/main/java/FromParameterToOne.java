
import java.util.Scanner;

public class FromParameterToOne {

    public static void printUntilNum(int num) {
        int a = 1;
        
        while (a <= num) {
            System.out.println(a);
            a++;
        }
    }

    public static void main(String[] args) {
        printUntilNum(5);

    }
}
