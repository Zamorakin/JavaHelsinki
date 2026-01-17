
import java.util.ArrayList;

public class RemoveLast {

    public static void main(String[] args) {
        ArrayList<String> strings = new ArrayList<>();

        strings.add("First");
        strings.add("Second");
        strings.add("Third");

        System.out.println(strings);

        removeLast(strings);
        removeLast(strings);

        System.out.println(strings);
    }
//i need a method that removes the last one

    public static void removeLast(ArrayList<String> strings) {

        int listSize = strings.size();
        int listDec = strings.size()-1;
            if (listSize > 0 ) {
                strings.remove(listDec);
            }
        }
    }
