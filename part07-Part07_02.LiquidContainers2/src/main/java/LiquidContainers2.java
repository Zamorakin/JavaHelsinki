
import java.util.Scanner;

public class LiquidContainers2 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        Container cont1 = new Container();
        Container cont2 = new Container();

        while (true) {
            System.out.println("First: " + cont1.contains() + "/100");
            System.out.println("Second: " + cont2.contains() + "/100");
            String input = scan.nextLine();

            if (input.equals("quit")) {
                break;
            }

            String[] parts = input.split(" ");
            String command = parts[0];
            int amount = Integer.valueOf(parts[1]);

            if (command.equalsIgnoreCase("add")) {
                cont1.add(amount);
            }

            if (command.equalsIgnoreCase("remove")) {
                cont2.remove(amount);
            }

            if (command.equalsIgnoreCase("move")) {
                int availableAmount = cont1.contains();

                // Calculate the actual amount that can be added to cont2
                int spaceLeftInCont2 = 100 - cont2.contains();
                int moveAmount = Math.min(amount, Math.min(availableAmount, spaceLeftInCont2));

                if (moveAmount > 0) { // Move only if there is space
                    cont2.add(moveAmount);
                    cont1.remove(moveAmount);
                }
            }
        }
    }
}
