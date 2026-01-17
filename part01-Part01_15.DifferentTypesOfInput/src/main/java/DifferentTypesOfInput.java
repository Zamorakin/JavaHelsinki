
import java.util.Scanner;

public class DifferentTypesOfInput {

    public static void main(String[] args) {
     Scanner scan = new Scanner(System.in);
     
        System.out.println("Give a string:");
        String first = scan.nextLine();
        
        System.out.println("Give an integer:");
        int int1 = Integer.valueOf(scan.nextLine());
        
        System.out.println("Give a double:");
        double dou1 = Double.valueOf(scan.nextLine());
        
        System.out.println("Give a boolean:");
        boolean exists = Boolean.valueOf(scan.nextLine());
        
        System.out.println("You gave the string " + first);
        System.out.println("You gave the integer " + int1);
        System.out.println("You gave the double " + dou1);
        System.out.println("You gave the boolean " + exists);
    }
}
