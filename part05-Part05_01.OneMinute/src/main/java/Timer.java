
public class Timer {

    private int hund;
    private int sec;

    public Timer() {
        this.hund = 00;
        this.sec = 00;
    }

    public int getHund() {
        return hund;
    }

    public int getSec() {
        return sec;
    }

    public void advance() {
        this.hund = this.hund + 1;
        if (hund >= 100) {
            this.hund = 00;
            this.sec = this.sec + 1;
        }
        if (sec >= 60) {
            this.sec = 00;
        }
    }

    @Override

    public String toString() {

        if (this.sec < 10 && hund < 10) {
            return "0" + this.sec + ":" + "0" + hund;
        }
        if (this.sec < 10) {
            return "0" + this.sec + ":" + hund;
        }
        String valueD = String.valueOf(sec + ":" + hund);
        return valueD;
    }
}
