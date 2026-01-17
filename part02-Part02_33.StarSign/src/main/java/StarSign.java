
public class StarSign {

    public static void printStars(int number) {
        int z = 1;
        String star = ("*");
        while (z <= number) {
            System.out.print("" + star);
            z++;
        }
        System.out.println("");
    }

    public static void printSquare(int size) {
        int x = 1;
        int z = size;
        while (x <= size) {
            printStars(z);
            x++;
        }
    }

    public static void printRectangle(int width, int height) {
        int a = 1;
        while (a <= height) {
            printStars(width);
            a++;
        }
    }

    public static void printTriangle(int size) {
        int a = 1;
        int b = 1;
        while (a <= size) {
            printStars(b);
            a++;
            b++;
        }
    }

    public static void main(String[] args) {
        printStars(3);
        printSquare(4);
        printRectangle(17, 3);
        printTriangle(7);
    }
}
