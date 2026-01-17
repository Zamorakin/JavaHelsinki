
public class Apartment {

    private int rooms;
    private int squares;
    private int pricePerSquare;

    public Apartment(int rooms, int squares, int pricePerSquare) {
        this.rooms = rooms;
        this.squares = squares;
        this.pricePerSquare = pricePerSquare;
    }

    public boolean largerThan(Apartment compared) {
        if (this.squares > compared.squares) {
            return true;
        }
        if (this.squares < compared.squares) {
            return false;
        }
        return false;
    }

    public int priceDifference(Apartment compared) {
        double apart1 = (this.squares * this.pricePerSquare);
        double apart2 = (compared.squares * compared.pricePerSquare);
        int diff = (int) Math.abs(apart1-apart2);
            
        return diff;
    }

    public boolean moreExpensiveThan(Apartment compared) {
        if ((this.squares * this.pricePerSquare) > (compared.squares * compared.pricePerSquare)) {
            return true;
        }
        if ((this.squares * this.pricePerSquare) < (compared.squares * compared.pricePerSquare)) {
            return false;
        }
        return false;
    }

}
