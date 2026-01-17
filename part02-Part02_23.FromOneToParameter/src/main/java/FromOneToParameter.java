
import java.util.Scanner;

public class FromOneToParameter {
    public static void main(String[] args) {
        printUntilNum(2);

    }
}

    public static void printUntilNum(int num) {
        int a = 1;
        
        while (a <= num) {
            System.out.println(a);
            a++;
        }
    }

