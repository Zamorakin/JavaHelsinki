////sorts by length to find highest.. Wait. It's always going to be greater than 1. I fixed it. I remember making that error back when I was 
//first learning lists. Hehe. 
//need to redo this so it goes through the highest number and returns the String form of the name. 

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

    public String longest() {

        if (elements.isEmpty()) {
            return null; // returns null if collection is empty
        }
        int high = 0;
        String longN = this.name;
        
        for (String elem : elements) { //goes through list one by one
            if (elem.length() > high) {
                high = elem.length();//saves the highest 
                longN = elem;//elem is the part of the list we want to return, because it returns the nelement  that is the longest. 
            }

        }
        return longN;
    }
}
