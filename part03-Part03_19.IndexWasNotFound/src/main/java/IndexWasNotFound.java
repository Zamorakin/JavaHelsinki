
import java.util.Scanner;

public class IndexWasNotFound {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] array = new int[10];
        array[0] = 6;
        array[1] = 2;
        array[2] = 8;
        array[3] = 1;
        array[4] = 3;
        array[5] = 0;
        array[6] = 9;
        array[7] = 7;

        // Implement the search functionality here
        System.out.print("Search for?");
        int searching = Integer.valueOf(scanner.nextLine());

        boolean found = false; // This will track if the number was found
        int index = 0;

        while (index < array.length) {
            if (array[index] == searching) { // If a match is found
                System.out.println(searching + " is at index " + index + ".");
                found = true; // Set found to true
                break; // Exit the loop once the number is found
            }
            index++;
        }

        if (!found) { // If we finish the loop and no match was found
            System.out.println(searching + " was not found.");
        }
    }
}
