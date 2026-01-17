
import java.util.Scanner;

public class LastWords {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            String text = scanner.nextLine();
            String[] pieces = text.split(" ");
            if (text.isEmpty()) {
                break;
            }
            for (int i = 0; i < pieces.length; i++) {

            }
            int var1 = pieces.length-1;
            String one = pieces[0];
            System.out.println(pieces[var1]);
        }
    }
}