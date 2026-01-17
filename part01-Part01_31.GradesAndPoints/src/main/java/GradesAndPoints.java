
import java.util.Scanner;

public class GradesAndPoints {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Give points[0-100]:");
        int gra = Integer.valueOf(scan.nextLine());
        
        if (gra < 0) { //Ordered like this in order to condense code properly; 
                //otherwise would have to program twice the amount of else ifs
            System.out.println("Grade: Impossible!");
        } else if (gra >= 101) {
            System.out.println("Grade: Incredible!");
        } else if (gra >= 90) {
            System.out.println("Grade: 5");
        } else if (gra >= 80) {
            System.out.println("Grade: 4");
        } else if (gra >= 70) {
            System.out.println("Grade: 3");
        } else if (gra >= 60) {
            System.out.println("Grade: 2");
        } else if (gra >= 50) {
            System.out.println("Grade: 1");
        } else if (gra <= 49) {
            System.out.println("Grade: failed");     
        }
    } 
}

