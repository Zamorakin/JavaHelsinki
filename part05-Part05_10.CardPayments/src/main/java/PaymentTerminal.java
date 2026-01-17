
public class PaymentTerminal {

    private double money;  // amount of cash
    private int affordableMeals; // number of sold affordable meals
    private int heartyMeals;  // number of sold hearty meals

    public PaymentTerminal() {
        this.money = 1000;
    }

    public double eatAffordably(double payment) {
        payment = payment;
        if (payment < 2.50) {
            return payment;
        }
        affordableMeals += 1;
        money += 2.50;
        return payment - 2.50; //now returning 1010.00 instead of 1009.70 i think.
    }

    public double eatHeartily(double payment) {
        payment = payment;
        if (payment < 4.30) {
            return payment; 
        }
        heartyMeals += 1;
        money += 4.30;
        return payment - 4.30;
    }

    public boolean eatAffordably(PaymentCard card) {
        if (2.50 > card.balance()) {
            return false;
        }
        if (2.50 < card.balance()) {
            affordableMeals += 1;
        }
        if (2.50 == card.balance()) {
            affordableMeals += 1;
            card.addMoney(-2.50);
            return true;
        }
        return card.takeMoney(2.50);
    }

    public boolean eatHeartily(PaymentCard card) {
        if (4.30 > card.balance()) {
            return false;
        }
        if (4.30 < card.balance()) {
            heartyMeals += 1;
        }
        if (4.30 == card.balance()) {
            heartyMeals += 1;
            card.addMoney(-4.30);
            return true;
        }

        return card.takeMoney(4.30);
    }

    public void addMoneyToCard(PaymentCard card, double sum) {
        card = card;
        sum = sum;
        if (sum < 0) {
            card.addMoney(0);
            System.out.println(money);
        }
        if (sum > 0) {
            card.addMoney(sum);
            money += sum;
            System.out.println(money);

        }
    }

    @Override
    public String toString() {
        return "money: " + money + ", number of sold affordable meals: " + affordableMeals + ", number of sold hearty meals: " + heartyMeals;
    }
}
