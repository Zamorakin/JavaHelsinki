
import java.util.Scanner;

public class mainProgram {

    public static void main(String[] args) {
        // NB! Do not create other scanner objects than the one below
        // if and when you create other classes, pass the scanner to them
        // as a parameter

        Scanner scan = new Scanner(System.in);
        Database birdBase = new Database();

        while (true) {
            String command = scan.nextLine().toLowerCase();

            if (command.equalsIgnoreCase("quit")) {
                break;
            }

            if (command.equalsIgnoreCase("add")) {
                System.out.println("Name: ");
                String common = scan.nextLine();

                System.out.println("Name in Latin: ");
                String latin = scan.nextLine();

                int observations = 0;
                birdBase.add(common, latin, observations);

            }

            if (command.equalsIgnoreCase("all")) {
                birdBase.printSpecies();
            }

            if (command.equalsIgnoreCase("one")) {
                System.out.println("Bird?");
                String name = scan.nextLine();
                birdBase.one(name);
            }

            if (command.equalsIgnoreCase("observation")) {
                System.out.println("Bird?");
                String observ = scan.nextLine();
                birdBase.observ(observ);
            }
        }
    }
}
