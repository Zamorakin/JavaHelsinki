
import java.util.ArrayList;
import java.util.Scanner;

public class PersonalDetails {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int sum = 0;
        int counter = 0;
        double avg = 0; 
        String word = "";
        int longBoy = 0;
        while (true) {
            String input = scanner.nextLine();
            if (input.equals("")) {
                break;
            }

            String[] parts = input.split(",");
            sum = sum + Integer.valueOf(parts[1]);
            counter++; 
            
            String name = parts[0];
            int length = name.length();
            
            if (counter > 0) {
                avg = ((double)sum/counter);
            }
            if (longBoy < length) {
                longBoy = length;
                word = name;
            }
        }
        System.out.println("Longest name: " + word);
        System.out.println("Average of the birth years: " + avg);
    }
}
