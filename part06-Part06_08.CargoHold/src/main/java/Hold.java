
import java.util.ArrayList;

public class Hold {

    private ArrayList<Suitcase> hold = new ArrayList<>();

    private int maxW;

    public Hold(int maxW) {
        this.maxW = maxW;
    }

    public void addSuitcase(Suitcase suitcase) {

        int totalW = 0;
        for (Suitcase suitcases : hold) {
            totalW += suitcases.totalWeight();

        }
        if (totalW + suitcase.totalWeight() < maxW || totalW + suitcase.totalWeight() == maxW) {
            totalW += suitcase.totalWeight();
            hold.add(suitcase);
        }
        return;
    }

    public int totalWeight() {
        int total = 0;
        for (Suitcase totalW : hold) {
            total += totalW.totalWeight();
        }
        return total;
    }

    public void printItems() {
        if (hold.isEmpty()) {
            return;
        }
        for (Suitcase suitcases : hold) {
            suitcases.printItems();
        }
    }

    @Override
    public String toString() {
        return hold.size() + " suitcases (" + totalWeight() + "kg)";
    }
}
