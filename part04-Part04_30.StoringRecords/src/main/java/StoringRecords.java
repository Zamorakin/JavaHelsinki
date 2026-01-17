
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class StoringRecords {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Filename:");
        String file = scan.nextLine();
 
        ArrayList<Person> records = readRecordsFromFile(file);
        System.out.println("Persons: " + records.size());
        System.out.println("Persons:");
        for (Person person : records) {
            System.out.println(person);

        }
    }

    public static ArrayList<Person> readRecordsFromFile(String file) {
        ArrayList<Person> persons = new ArrayList<>();

        try ( Scanner scannee = new Scanner(Paths.get(file))) {
            while (scannee.hasNextLine()) {
                String line = scannee.nextLine();
                
                String[]parts = line.split(",");
                String word = parts[0];
                int age = Integer.valueOf(parts[1]);
                
                persons.add(new Person(word, age));
            }
        } catch (Exception E) {
            System.out.println("Error: " + E.getMessage());
        }
        //
        // Write here the code for reading from file
        // and printing the read records
        return persons;

    }
}
