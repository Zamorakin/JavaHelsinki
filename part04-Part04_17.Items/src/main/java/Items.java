
import java.util.ArrayList;
import java.util.Scanner;

public class Items {

    public static void main(String[] args) {

        ArrayList<Item> items = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        // implement here your program that uses the class Item

        while (true) {
            System.out.println("Enter a name, empty will stop: ");
            String name = scanner.nextLine();
            if (name.isEmpty()) {
                break;
            }
            items.add(new Item(name));
        }
        
        for (int i=0; i < items.size();i++) {
            System.out.println(items.get(i));
        }
        items.toString();
    }
}
