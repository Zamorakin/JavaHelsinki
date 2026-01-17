
import java.util.ArrayList;

public class Suitcase {

    private int maxW;
    private ArrayList<Item> sc = new ArrayList<>();

    public Suitcase(int limit) {
        this.maxW = limit;
    }

    public void addItem(Item item) {
        int sum = 0;
        
        for (Item list : sc) {
            sum += list.getWeight();
        } 
        if (sum + item.getWeight() < maxW || sum +item.getWeight() == maxW) {
            sc.add(item);
        }
    }

    public void printItems() {
        if (sc.isEmpty()) {
            
        }
        for (Item list : sc) {
            System.out.println(list);
        }
    }

    public int totalWeight() {
        int tot = 0;
        if (sc.isEmpty()) {
            return tot;
        }
        for (Item add : sc) {
            tot += add.getWeight();
        }
        return tot;
    }

    public Item heaviestItem() {
        if (sc.isEmpty()) {
            return null;
        }

        Item begin = sc.get(0);

        for (Item heav : sc) {
            if (heav.getWeight() > begin.getWeight()) {
                begin = heav;
            }
        }
        return begin;
    }

    @Override
    public String toString() {
        int total = 0;
        if (sc.isEmpty()) {
            return "no items (" + total + " kg)";
        }
        for (Item list : sc) {
            if (!(total + list.getWeight() > maxW)) {
                total += list.getWeight();
            }
        }

        if (sc.size() > 1) {
            return sc.size() + " items (" + total + " kg)";
        }

        if (sc.size() == 1) {
            return sc.size() + " item (" + total + " kg)";
        }

        return sc.size() + " items (" + total + " kg)";
    }
}
