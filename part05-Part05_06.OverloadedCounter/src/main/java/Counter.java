
/**
 *
 * @author 13198
 */
public class Counter {

    private int value;

    public Counter() {
        this.value = 0;
    }

    public Counter(int startValue) {
        this.value = startValue;
    }

    public int value() {
        return value;
    }

    public void increase() {
        value++;
    }

    public void increase(int increaseBy) {
        if (increaseBy < 0) {
            return;
        }
        value += increaseBy;
    }

    public void decrease() {
        value--;
    }
public void decrease(int amount) {
    if (amount < 0) {
        return; // Handle negative input as per requirements
    }
    value -= amount;
}
    public void decreaseBy(int decreaseBy) {

        value = -decreaseBy;
    }
}
