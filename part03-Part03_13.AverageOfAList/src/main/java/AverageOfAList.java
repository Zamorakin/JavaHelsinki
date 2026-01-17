
import java.util.ArrayList;
import java.util.Scanner;

public class AverageOfAList {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double sum = 0;
        double ttl = 0;
        ArrayList<Double> list = new ArrayList<>();
        while (true) {
            Double input = Double.valueOf(scanner.nextLine());
            sum += input;
            ttl += 1;
                
            if (input == -1) {
                ttl += -1;
                break;
            }

            list.add(input);
            double avg = sum / ttl;
            System.out.println("Average: " + avg);
        }
    }
}
