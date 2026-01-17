
/**
 *
 * @author 13198
 */
import java.util.ArrayList;

public class Stack {

    private ArrayList<String> stacks;

    public Stack() {
        this.stacks = new ArrayList<>();
    }

    public boolean isEmpty() {
        for (String con : stacks) {
            if (con.contains("") || con.contains(" ")) {
                return false; //if empty, returns false/empty
            }
        }
        if (!(stacks.contains("abcdefghijklmnopqrstyvwyxz"))) { //if our list does contain anything, it returns true.
            return true; //Not sure how it wanted me to complete this, but here it is. 
        }

        return false;
    }

    public void add(String value) {
        stacks.add(value);
    }

    public String take() {
        int s = stacks.size();
        String top = (stacks.get(s-1));//s-1 ensures it goes to the most recent one. s itself is empty, since it starts at 0.  Forgot about that for a mere second, woops.
        stacks.remove(s-1);//removes the latest entry.
        return top;
    }
    
    
    public ArrayList<String> values() {
        ArrayList<String> news = new ArrayList<String>(); //creates new ArrayList and returns it.
        for (String item : stacks) {
            news.add(item);
        }
        return news;
    }
}
