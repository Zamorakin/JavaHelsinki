
public class Statistics {

    private int count;
    private int sum;

    public Statistics() {
    }

    public void addNumber(int number) {
        sum = sum + number;
        this.count++;
    }

    public int getCount() {
        return this.count;
    }

    public int sum() {
        this.sum = sum;
        return sum;
    }
//fixing this requires i think calling the sum from another field hmm

    public double average() {
        if (this.count == 0) {
            return 0.0; // Return 0.0 if no numbers have been added
        }
        return (double) this.sum / this.count; // Otherwise, return the average

    }
}
