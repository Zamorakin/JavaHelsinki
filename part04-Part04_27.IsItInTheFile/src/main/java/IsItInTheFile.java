//File asks user for name of file to be read. Searches for file and searches for desired string.
//
//
//

import java.nio.file.Paths;
import java.util.Scanner;

public class IsItInTheFile {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Name of the file:");
        String file = scanner.nextLine();

        System.out.println("Search for:");
        String searchedFor = scanner.nextLine();

        try ( Scanner scannee = new Scanner(Paths.get(file))) {
            boolean found = false;
            while (scannee.hasNextLine()) {
                String row = scannee.nextLine();

                if (row.equalsIgnoreCase(searchedFor)) {
                    System.out.println("Found!");
                    found = true;
                } if (!found) {
                    System.out.println("Not found.");
                }//so it's not reading the whole file.
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            System.out.println("Reading the file " + file + " failed.");
        }
    }
}
