
import java.util.Scanner;

public class Swap {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] array = new int[5];
        array[0] = 1;
        array[1] = 3;
        array[2] = 5;
        array[3] = 7;
        array[4] = 9;

        int index = 0;
        while (index < array.length) {
            System.out.println(array[index]);
            index++;
        }
        System.out.println("Give two indices to swap:");
        int swap = Integer.valueOf(scanner.nextLine());
        int swap2 = Integer.valueOf(scanner.nextLine());
        int helper = array[swap]; //saves the original swap
        array[swap] = array[swap2]; //changes swap2 to swap1's indice
        array[swap2] = helper;
        
        index = 0;
        while (index < array.length) {
            System.out.println(array[index]);
            index++;
        }
    }
}
