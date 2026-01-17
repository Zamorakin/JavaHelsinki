
import java.util.Scanner;

public class TextUI {

    private SimpleDictionary simple;
    private Scanner scanner;

    public boolean command() {

        return false;
    }

    public TextUI(Scanner scanner, SimpleDictionary dictionary) {
        this.simple = dictionary;
        this.scanner = scanner;
    }

    public void start() {

        while (true) {
            System.out.println("Command:");
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("end")) {
                System.out.println("Bye bye!");
                break;
            }

            if (input.equalsIgnoreCase("add")) {
                System.out.println("Word:");
                String word = scanner.nextLine();
                System.out.println("Translation:");
                String trans = scanner.nextLine();
                simple.add(word, trans);
                continue;
                
            }
            if (input.equalsIgnoreCase("search")) {
                System.out.println("To be translated:");
                String w2 = scanner.nextLine();
                String translation = simple.translate(w2);

                if (translation != null) {
                    System.out.println(translation);
                } else {
                    System.out.println("Word " + w2 + " was not found.");
                }

            } else {
                System.out.println("Unknown command.");
                continue;
            }
        }
    }

}
