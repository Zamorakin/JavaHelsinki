
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        ArrayList<TelevisionProgram> programs = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            String name = scanner.nextLine();
            if (name.isEmpty()) {
                break;
            }
            int duration = Integer.valueOf(scanner.nextLine());
            programs.add(new TelevisionProgram(name, duration));
        }
        System.out.println("Program's maximum duration?");
        int max = Integer.valueOf(scanner.nextLine());

        for (TelevisionProgram info : programs) {
            int time = info.getDuration();
            if (time <= max) {
                System.out.println(info.toString());
            }
        }
    }
}
