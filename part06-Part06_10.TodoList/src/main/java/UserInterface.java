
import java.util.ArrayList;
import java.util.Scanner;

public class UserInterface {

    private TodoList toDo;
    private Scanner scanner;

    public UserInterface(TodoList toDo, Scanner scanner) {
        this.toDo = toDo;
        this.scanner = scanner;
    }

    public void start() {

        if (toDo == null) {
            System.out.println("toDo is null!");
            
        }
        while (true) {
            System.out.println("Command: ");
            String command = scanner.nextLine();

            if (command.equalsIgnoreCase("stop")) {
                break;
            }

            if (command.equalsIgnoreCase("add")) {
                String addit = scanner.nextLine();
                toDo.add(addit);
                
            }
            
            if (command.equalsIgnoreCase("list")) {
                toDo.print();
            }
            if (command.equalsIgnoreCase("remove")) {
                System.out.println("Which one is removed?");
                int rem = Integer.valueOf(scanner.nextLine());
                toDo.remove(rem);
            }
        }
    }
}
