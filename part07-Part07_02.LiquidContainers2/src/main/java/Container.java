
public class Container {

    private int creation;

    public Container() {
        this.creation = 0;
    }

    public int contains() {
        return creation;
    }

    public void add(int amount) {
        if (amount < 0) {
            return;
        }
        
        creation += amount;
        
        if (creation > 100) {
            creation = 100;
        }
    }

    public void remove(int amount) {
        if (amount < 0) {
            return;
        }
        
        creation = creation - amount;
       
        if (creation < 0) {
            creation = 0;
        }

    }

    @Override
    public String toString() {
        return creation + "/100";
    }
}
