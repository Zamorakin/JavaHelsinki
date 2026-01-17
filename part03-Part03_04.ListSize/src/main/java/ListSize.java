
import java.util.ArrayList;
import java.util.Scanner;

public class ListSize {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int ttl = 0;
        ArrayList<String> list = new ArrayList<>();
        
        while (true) {
            String input = scanner.nextLine();
            if (input.equals("")) {
                break;
            }

            list.add(input);
            ttl++;
        }
        int lt = ttl - 1; 
        System.out.println("In total: " + ttl);
        System.out.println(list.get(lt));
    }
}
