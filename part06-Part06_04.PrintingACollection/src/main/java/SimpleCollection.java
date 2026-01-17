
import java.util.ArrayList;

public class SimpleCollection {

    private String name;
    private ArrayList<String> elements;

    public SimpleCollection(String name) {
        this.name = name;
        this.elements = new ArrayList<>();
    }

    public void add(String element) {
        this.elements.add(element);
    }

    public ArrayList<String> getElements() {
        return this.elements;
    }

    @Override
    public String toString() {
        int i = elements.size();
        String str = "";

        for (String item : elements) {
            str = str + item + "\n";
        }
        
        if (elements.isEmpty()) {
            return "The collection " + this.name + " is empty.";
        }

        if (elements.size() == 1) {
            return "The collection " + this.name + " has 1 element:" + "\n" + str.trim();
        }

        if (i > 0) {
            return "The collection " + this.name + " has " + i + " elements:" + "\n" + str.trim(); 
        }

        return "";
    }
}
