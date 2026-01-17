
public class Main {

    public static void main(String[] args) {
       Item book = new Item("Lord of the rings", 2);
        Item phone = new Item("Nokia 3210", 1);
        Item brick = new Item("brick", 4);
        Item bricks = new Item("brick pallet", 1000);
        
        Suitcase adasCase = new Suitcase(10);
        adasCase.addItem(book);
        adasCase.addItem(phone);

        Suitcase pekkasCase = new Suitcase(10);
        pekkasCase.addItem(brick);

        Suitcase pallet = new Suitcase(1000);
        pallet.addItem(bricks);
        
        Hold hold = new Hold(1500);
        hold.addSuitcase(adasCase);
        hold.addSuitcase(pekkasCase);
        hold.addSuitcase(pallet);
        
        System.out.println("The suitcases in the hold contain the following items:");
        hold.printItems();
    }
}
