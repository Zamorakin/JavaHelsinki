
import java.nio.file.Paths;
import java.util.Scanner;

public class RecordsFromAFile {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Name of the file?");
        String name = scanner.nextLine();

        try ( Scanner scannee = new Scanner(Paths.get(name))) {
            while (scannee.hasNextLine()) {
                String line = scannee.nextLine();

                String[] parts = line.split(",");
                String word = parts[0];
                int age = Integer.valueOf(parts[1]);

                if (age > 1) {
                    System.out.println(word + ", " + "age: " + age + " years");
                }
                if (age == 1) {
                    System.out.println(word + ", " + "age: " + age + " year");
                }
                if (age==0) {
                    System.out.println(word + ", " + "age: " + age + " years");
                }
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
