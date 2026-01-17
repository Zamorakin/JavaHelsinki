
import java.util.Scanner;

public class LeapYear {

    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        
        System.out.println("Give a year: ");
        int yr = Integer.valueOf(reader.nextLine());
            
        if (yr % 400 == 0) {
            System.out.println("That year is a leap year.");
        } else if (yr % 100 == 0) {
            System.out.println("That year is not a leap year.");
        } else if (yr % 4 == 0) {
            System.out.println("That year is a leap year.");
        } else {
            System.out.println("That year is not a leap year.");
        }         
    }
}

