
import java.util.Scanner;

public class Login {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String userAl = "alex";
        String userEma = "emma";
        String passAl = "sunshine";
        String passEma = "haskell";

        while (true) {
            System.out.println("Enter username:");
            String user = scanner.nextLine();
            System.out.println("Enter password:");
            String pass = scanner.nextLine();

            if (user.equals(userAl) && pass.equals(passAl)) {
                System.out.println("You have successfully logged in!");
                break;
            }
            if (user.equals(userEma) && pass.equals(passEma)) {
                System.out.println("You have successfully logged in!");
                break;

            } else {
                System.out.println("Incorrect username or password!");
                break;
            }
        }
    }
}
