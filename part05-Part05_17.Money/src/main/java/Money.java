
public class Money {

    private final int euros;
    private final int cents;

    public Money(int euros, int cents) {

        if (cents > 99) {
            euros = euros + cents / 100;
            cents = cents % 100;
        }

        this.euros = euros;
        this.cents = cents;
    }

    public int euros() {
        return this.euros;
    }

    public int cents() {
        return this.cents;
    }

    public Money plus(Money addition) {
        Money newMoney = new Money(this.euros + addition.euros, this.cents + addition.cents);//so making a new construct to add money, since the euros/cents are immutable. 
        return newMoney;
    }

    public boolean lessThan(Money compared) {
        Money compare = new Money(compared.euros, compared.cents);
        int compCents = ((compared.euros * 100) + compared.cents);
        int origCents = ((this.euros * 100) + this.cents);

        if (compCents > origCents) {
            return true;
        }
        if (origCents > compCents) {
            return false;
        }
        if (origCents == compCents) {
            return false;
        }
        return false;
    }

    public Money minus(Money decreaser) {
        int decCents = (decreaser.euros * 100) + decreaser.cents;
        int initAmt = (this.euros * 100) + this.cents;
        int finalAmt = (initAmt - decCents);
        
        if (finalAmt < 0) {
            finalAmt = 0;
        }
        
        int dollars = finalAmt / 100;
        int cents = finalAmt % 100;
        Money result = new Money(dollars, cents);

        return result;
    }

    public String toString() {
        String zero = "";
        if (this.cents < 10) {
            zero = "0";
        }

        return this.euros + "." + zero + this.cents + "e";
    }

}
