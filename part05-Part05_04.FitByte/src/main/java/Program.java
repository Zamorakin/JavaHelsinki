
public class Program {

    public static void main(String[] args) {

        Fitbyte fitbyte = new Fitbyte(30, 60);

        double percentage = 0.5;

        double target = fitbyte.targetHeartRate(percentage);
        System.out.println("Target " + (percentage * 100) + "% of maximum: " + target);
        percentage += 0.1;
    }

}
