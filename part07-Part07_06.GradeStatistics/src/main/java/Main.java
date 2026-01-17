
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Stats stats = new Stats();

        System.out.println("Enter point totals, -1 stops:");

        while (true) {
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("-1")) {
                System.out.println("Point average (all): " + stats.listCheck());
                
                if (stats.passingAvg() == -1) { //So the point of this is if the program returns -1, it means that the average was not achieved.
                    System.out.println("Point average(passing): -");
                    System.out.println("Pass percentage: " + stats.passPerc());
                    stats.gradeDist();
                    break;
                }

                System.out.println("Point average(passing): " + stats.passingAvg());
                System.out.println("Pass percentage: " + stats.passPerc());
                stats.gradeDist();
                break;
            }

            if (Integer.valueOf(input) < 0 || Integer.valueOf(input) > 100) {
                continue;
            } else {
                stats.add(Integer.valueOf(input));
            }
        }

    }
}
