
import java.util.Arrays;
import java.util.ArrayList;
import java.util.Collections;

public class Main {

    public static void main(String[] args) {
        // insert test code here

        int[] array = {3, 1, 5, 99, 3, 12};
        String[] at = {"d", "a", "g", "z", "t", "y", "s"};
        ArrayList<Integer> sortie = new ArrayList<>();
        ArrayList<String> alpha = new ArrayList<>();
        sortie.add(313);
        sortie.add(25);
        sortie.add(8);
        sortie.add(11);
        sortie.add(13);
        sortie.add(7);
        alpha.add("a");
        alpha.add("x");
        alpha.add("e");
        alpha.add("x");
        alpha.add("g");
        alpha.add("s");

        Main.sort(at);
        Main.sortIntegers(sortie);
        Main.sortStrings(alpha);

    }

    public static void sort(int[] array) {
        Arrays.sort(array);
        System.out.println(Arrays.toString(array));
    }
//adds to list for conversion & sorting

    public static void sort(String[] array) {
        Arrays.sort(array);
        System.out.println(Arrays.toString(array));
    }

    public static void sortIntegers(ArrayList<Integer> integers) {
        Collections.sort(integers);
        System.out.println(integers);
    }

    public static void sortStrings(ArrayList<String> strings) {
        Collections.sort(strings);
        System.out.println(strings);
    }
}
//ArrayList<Integer> arrayConv = new ArrayList<>();
// for (int i = 1; i < array.length - 1; i++) {
// int add = Integer.valueOf(array[i]);
//   arrayConv.add(add);

// }
//  Collections.sort(arrayConv);
      //  System.out.println(arrayConv);
