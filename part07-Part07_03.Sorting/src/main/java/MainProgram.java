
import java.util.Arrays;

public class MainProgram {

    public static void main(String[] args) {

        int[] numbers = {8, 3, 7, 9, 1, 2, 4};
        MainProgram.sort(numbers);
        System.out.println(Arrays.toString(numbers));
    }

    public static int smallest(int[] array) {
        if (array.length == 0 || array == null) {
            return -1;
        }

        int sort = array[0];
        
        for (int numSort : array) {
            if (numSort < sort) {
                sort = numSort;
            }
        }
        return sort;
    }

    public static int indexOfSmallest(int[] array) {
        if (array.length == 0 || array == null) {
            return -1;
        }
        
        int min = array[0]; // Store the smallest value
        int minIndex = 0;   // Store the index of the smallest value

        for (int i = 1; i < array.length; i++) {
            if (array[i] < min) {
                min = array[i];
                minIndex = i;
            }
        }
        return minIndex;
    }

    public static int indexOfSmallestFrom(int[] table, int startIndex) {
        if (table == null) {
            return -1;
        }
        int index = startIndex; // Fix: Start at startIndex, not 0
        for (int i = startIndex; i < table.length; i++) {
            if (table[i] < table[index]) {
                index = i;
            }
        }
        return index;
    }

    public static void swap(int[] array, int index1, int index2) {//index1 is the position of the first index. Index2 is the second..
        if (array.length == 0 || array == null) {
            return;
        }

        int valSav = array[index1];//saves index1
        array[index1] = array[index2];//sets array's index1 to index2
        array[index2] = valSav; //sets index2 to saved value
    }


    public static void sort(int[] array) {
        if (array.length == 0 || array == null) {
            return;
        }

        MainProgram.swap(array, 0, MainProgram.indexOfSmallest(array)); //make sure it isn't array[1/0] rather than what you wanted to sort. Causes out of bounds error due to number not matching.
//should swap the original 0 and the smallest.

        for (int i = 0; i < array.length - 1; i++) { //array.length - 1 ensures it doesn't cause an error due to exceeding the array's bounds.
            int nex = MainProgram.indexOfSmallestFrom(array, i);//starts at 1, increases by one.. It needs to swap 
            MainProgram.swap(array, i, nex);
            System.out.println(Arrays.toString(array));
        }
    }
}
