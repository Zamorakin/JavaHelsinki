
import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class RecipeSearch {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Recipe recipeb = new Recipe();//it reads from a file moron. 
        
        UserInterface interf = new UserInterface(scanner, recipeb);
        interf.start();
      
    }
}
