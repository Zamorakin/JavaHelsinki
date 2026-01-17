
public class ArrayPrinter {

    public static void main(String[] args) {
        // You can test your method here
        int[] array = {5, 1, 3, 4, 2};
        printNeatly(array);
    }

    public static void printNeatly(int[] array) {
        int index = 0;

        while (index < array.length) {
            int add = array[index];
            if (index == array.length - 1) {
                // If it's the last element, print without comma
                System.out.print(add);
            } else {
                // Otherwise, print with a comma
                System.out.print(add + ", ");
            }
            index++;
        }
    }
}
