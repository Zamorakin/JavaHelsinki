
public class AdvancedAstrology {
    
    
    public static void printStars(int number) {
        int z = 1;
        String star = "*";
        while (z <= number) {
            System.out.print(star);
            z++;
        }
        System.out.println("");
    }

    public static void printSpaces(int number) {
        int a = 1;
        while (a <= number) {
            System.out.print(" ");
            a++;
        }
    }

    public static void printTriangle(int size) {
        int a = 1;
        while (a <= size) {
            int b = size - a;
            printSpaces(b);
            printStars(a);
            a++;
        }
    }

    public static void christmasTree(int height) {
        int a = 1;
        int c = 1;

        // Print the triangle part of the tree
        while (a <= height) {
            int b = height - a;
            printSpaces(b);
            printStars(c);
            a++;
            c += 2;
        }

        // Print the trunk
        printSpaces(height - 2);
        printStars(3);
        printSpaces(height - 2);
        printStars(3);
    }

    public static void main(String[] args) {
        printTriangle(4);
        christmasTree(8);
    }
}