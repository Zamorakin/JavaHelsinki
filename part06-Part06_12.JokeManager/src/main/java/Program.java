
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {

        JokeManager manager = new JokeManager();
        Scanner scanner = new Scanner(System.in);

        UserInterface ui = new UserInterface(manager, scanner);
        
        manager.addJoke("What's going on? No joke?");
        manager.addJoke("Nobody cares.");
        manager.drawJoke();
        manager.printJokes();
        
        ui.start();

    }
}
