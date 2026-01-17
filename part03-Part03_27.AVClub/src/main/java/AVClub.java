
import java.util.Scanner;

public class AVClub {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            String text = scanner.nextLine();
            String[] pieces = text.split(" ");

            if (text.isEmpty()) {
                break;
            }
            for (int i = 0; i < pieces.length; i++) {
                System.out.println(pieces[i]);
            }

            for (int i = 0; i < pieces.length; i++) {
                String save = pieces[i];

                if (save.contains("av")) {
                    System.out.println(pieces[i] + " was found");
                }
            }
        }
    }
}
