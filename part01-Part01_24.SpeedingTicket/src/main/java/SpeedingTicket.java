
import java.util.Scanner;

public class SpeedingTicket {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Give speed:");
        int int1 = Integer.valueOf(scanner.nextLine()); 
        
        if (int1 > 120) {
            System.out.println("Speeding ticket!");     
        }
        if (int1 < 120) {
        }
    }
}
