
public class Printer {

    public static void main(String[] args) {
        // You can test the method here
        int[] array = {5, 1, 3, 4, 2};
        printArrayInStars(array);
    }

    public static void printArrayInStars(int[] array) {
        int index = 0;
        String star = "*";
        
        while (index < array.length) {
            int num = array[index];
            index++;

            for (int i = 0; i < num; i++) {
                System.out.print(star);

            }
            System.out.println("");
        }
    }
}
