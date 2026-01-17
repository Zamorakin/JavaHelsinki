
public class PaymentCard {

    private double balance;

    public PaymentCard(double openingBalance) {
        this.balance = openingBalance;
    }

    public void eatAffordably() {
        while (balance - 2.60 < 0) { //checks if balance is < 0.
            balance = balance;
            System.out.println("Insufficient funds.");
            break;
        }
        if (balance - 2.60 >= 0) {
            balance = balance - 2.60;
        }
    }

    public void eatHeartily() {
        while (balance - 4.60 < 0) { //checks if balance is < 0.
            balance = balance;
            System.out.println("Insufficient funds.");
            break;
        }
        if (balance - 4.60 >= 0) {
            balance = balance - 4.60;
        }
    }

    public void addMoney(double amount) {
        balance = balance + amount;
        while (balance + amount >= 150) {
            balance = 150;
            break;
        } 
        while (amount <= 0) {
            balance += -amount;
            break;
        }
    }
    
    public String toString() { //returns the balance when the card balance is called 
        return "The card has a balance of " + balance + " euros";
    }
}
