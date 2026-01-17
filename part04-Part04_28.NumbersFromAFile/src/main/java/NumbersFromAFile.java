
import java.nio.file.Paths;
import java.util.Scanner;

public class NumbersFromAFile {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int count = 0;
        
        System.out.println("File? ");
        String file = scanner.nextLine();
        
        System.out.println("Lower bound? ");
        int lowerBound = Integer.valueOf(scanner.nextLine());

        System.out.println("Upper bound? ");
        int upperBound = Integer.valueOf(scanner.nextLine());

        try ( Scanner scannee = new Scanner(Paths.get(file))) {
            while (scannee.hasNextLine()) {
                int num = Integer.valueOf(scannee.nextLine());
                if (num >=lowerBound && num <= upperBound) {
                    System.out.println(num);
                    count++;
                    continue;
                }
            }
        } catch (Exception e) {

        }
        System.out.println("Numbers: " + count);
    }
}
