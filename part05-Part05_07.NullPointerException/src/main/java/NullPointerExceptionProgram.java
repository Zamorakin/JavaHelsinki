
import java.util.ArrayList;

public class NullPointerExceptionProgram {

    public static void main(String[] args) {

        Item one = new Item("Julio");
        System.out.println(one);
        one = null;
        one.getName();

    }
}
