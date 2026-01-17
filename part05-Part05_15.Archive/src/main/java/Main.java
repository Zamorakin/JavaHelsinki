
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Archive> archival = new ArrayList<>();

        while (true) {
            System.out.println("Identifier? (empty will stop)");
            String ID = scanner.nextLine();

            if (ID.isEmpty()) {
                break;
            }

            System.out.println("Name? (empty will stop)");
            String name = scanner.nextLine();

            if (name.isEmpty()) {
                break;
            }

            
            Archive archive = new Archive(name, ID);
            if (archival.contains(archive) || archival.contains(name) || archival.contains(ID)) {
                continue;
            }

            
            archival.add(archive);
        }

        System.out.println("==Items==");
        for (Archive items : archival) {
            System.out.println(items);
        }
    }
}
