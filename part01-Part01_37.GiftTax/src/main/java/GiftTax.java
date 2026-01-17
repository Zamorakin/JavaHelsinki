
import java.util.Scanner;

public class GiftTax {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
    
        System.out.println("Value of the gift?");
        int val = Integer.valueOf(scan.nextLine());
        
        if (val <= 4999) {
            System.out.println("No tax!");
        } else if (val >=5000 && val <= 25000)  {
            double dou1 = val;
            double dou2 = (100 + (dou1 - 5000) * 0.08);
            System.out.println("Tax: " + dou2 );
        } else if (val >= 25000 && val <= 55000) {
            double dou3 = val;
            double dou4 = (1700 +(dou3 - 25000) * 0.10);
            System.out.println("Tax: " + dou4);
        } else if (val > 55000 && val <= 200000) {       
            double dou5 = val;
            double dou6 = (4700 + (dou5 - 55000) * 0.12);
            System.out.println("Tax: " + dou6);
        } else if (val > 200000 && val <= 1000000) {
            double dou7 = val;
            double dou8 = (22100 + (dou7 - 200000) * 0.15);
            System.out.println("Tax: " + dou8);
        } else if (val > 1000000) {
            double dou9 = val;
            double dou10 = (142100 +(dou9 - 1000000) * 0.17);
            System.out.println("Tax: " + dou10);
           
        }
    }
}
    

