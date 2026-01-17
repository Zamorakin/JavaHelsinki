
import java.nio.file.Paths;
import java.util.Scanner;

public class PrintingASpecifiedFile {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("What file should have its contents printed?");
        String print = input.nextLine();

        try ( Scanner scanner = new Scanner(Paths.get(print))) {

            while (print.equalsIgnoreCase(print)) {
                String row = scanner.nextLine();
                System.out.println(row);
            }
        } catch (Exception e) {

        }
    }
}
