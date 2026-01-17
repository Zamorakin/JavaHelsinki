//System.out.println("What would you like printed?");
// String type2 = scan.nextLine();
//if (type2.equalsIgnoreCase("everything")) {
// for (BooksInfo info : books) {
//     System.out.println(info.toString());
//above code does not work for showing everything, had to revise loops to be separate but equal loop segregation wow.
//note to self: not submitting correctly for points(?) revised slightly as of 9:04 PM, yet no correct outcome. Check discord server for answers?  


import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        ArrayList<BooksInfo> books = new ArrayList<>();
        Scanner scan = new Scanner(System.in);

        while (true) {
            System.out.println("Book title? (No entry will end program.)");
            String title = scan.nextLine();
            if (title.isEmpty()) {
                break;
            }
            System.out.println("Pages?");
            int pageNum = Integer.valueOf(scan.nextLine());
            System.out.println("Publication year?");
            int pubJ = Integer.valueOf(scan.nextLine());

            books.add(new BooksInfo(title, pageNum, pubJ));//adds info to the list
        }
        // using == checks if its in memory, and therefore does not print correctly.
        //while(true) is not necessary, causes unnecessary loop. Would be nice maybe to print stuff separately repeatedly? 
        //fixed the issue where it wasn't resolving if statements in one question of What would you like printed.. Still not getting points. Should ask discord tomorrow.
        System.out.println("What would you like printed?");
        String type = scan.nextLine();
        if (type.equalsIgnoreCase("title") || type.equalsIgnoreCase("name")) {
            for (BooksInfo info : books) {
                System.out.println(info.getTitle());
            }
        }
        if (type.equalsIgnoreCase("everything")) {
            for (BooksInfo info2 : books) {
                System.out.println(info2.toString());
            }
        }
    }
}
