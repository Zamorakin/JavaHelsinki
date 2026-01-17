
import java.util.ArrayList;
import java.util.HashMap;

public class TodoList {

    private ArrayList<String> list = new ArrayList<>();

    public TodoList() {
        this.list = new ArrayList<>();
    }

    public void add(String task) {
        if (task.isEmpty()) {
            System.out.println("Input not suitable.");
        } else {
            list.add(task);
        }
    }

    public void print() {
        if (list.isEmpty()) {
            System.out.println("List is empty.");
            return;
        }
        if (!list.isEmpty()) {
            for (String print : list) {
                int spot = list.indexOf(print);
                System.out.println(spot+1 + ": " + print);//shows the numbers in correct index location: spot+1 ensures it's numbered correctly in list instead of 0.1.2.3...
            }

        }
    }

    public void remove(int number) {
        if (list.isEmpty()) {
            System.out.println("List is empty.");
            return;
        }
        list.remove(number-1);//this removes the proper listed item. 
    }
}
