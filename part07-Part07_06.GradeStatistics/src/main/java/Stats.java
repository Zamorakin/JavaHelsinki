/*
 * 
 * 
 */

/**
 *
 *
 */
import java.util.ArrayList;

public class Stats {

    ArrayList<Integer> list = new ArrayList<>();

    public Stats() {

    }

    public int add(int points) {
        if (points < 0 || points > 100) {
            return -1;

        } else {
            list.add(points);
        }
        return -1;
    }

    public double listCheck() {
        if (list.size() == 0) {
            return -1;
        }

        double average = 0;
        for (int i = 0; i < list.size(); i++) {
            //System.out.println(list.get(i)); bug checking
            average += list.get(i);
        }

        average /= list.size();
        double avg = average;
        return avg;
    }

    public double passingAvg() {
        if (list.size() == 0) {
            return -1;
        }

        double passingAvg = 0;
        double passingNum = 0;
        for (int i = 0; i < list.size(); i++) {
            //System.out.println(list.get(i)); bug checking
            if (list.get(i) >= 50) {
                passingAvg += list.get(i);
                passingNum++;
            }
        }

        if (passingNum == 0) {
            return -1;
        }

        passingAvg /= passingNum;
        return passingAvg;
    }

    public double passPerc() {
        if (list.size() == 0) {
            return -1;
        }
        double pass = 0;
        double n = 0;

        for (int i = 0; i < list.size(); i++) {
            n++;
            if (list.get(i) >= 50) {
                pass++;
            }
        }

        if (n == 0) {
            return 0.0;
        }

        double perc = 100 * ((pass / n));
        return perc;
    }

    public static void printStars(int number) {
        int a = 1;
        String star = ("*");
        while (a <= number) {
            System.out.print(star);
            a++;
        }
        System.out.println("");//removing this breaks the program
    }

    public double gradeDist() {

        int fail = 0;
        int d = 0;
        int c = 0;
        int b = 0;
        int ba = 0;
        int a = 0;
        System.out.println("Grade distribution:");
        for (int i = 0; i < list.size(); i++) {

            if (list.get(i) >= 90 ) {
                a++;
            }
            if (list.get(i) >= 80 && list.get(i) < 90) {
                ba++;
            }
            if (list.get(i) >= 70 && list.get(i) < 80) {
                b++;
            }
            if (list.get(i) >= 60 && list.get(i) < 70) {
                c++;
            }
            if (list.get(i) >= 50 && list.get(i) < 60) {
                d++;
            }
            if (list.get(i) < 50) {
                fail++;
            }
        }

        if (fail > 0 || d > 0 || c > 0 || b > 0 || ba > 0 || a > 0) {
            System.out.print("5: ");
            printStars(a);

            System.out.print("4: ");
            printStars(ba);

            System.out.print("3: ");
            printStars(b);

            System.out.print("2: ");
            printStars(c);

            System.out.print("1: ");
            printStars(d);

            System.out.print("0: ");
            printStars(fail);

        }
        return -1;
    }
}
