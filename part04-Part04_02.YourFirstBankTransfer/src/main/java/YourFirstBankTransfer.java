
public class YourFirstBankTransfer {

    public static void main(String[] args) {
        // Do not touch the code in Account.java
        
        Account mattAccount = new Account("Matthews account", 1000); 
        Account myAcc = new Account("My account", 0);
        
        System.out.println(mattAccount);
        System.out.println(myAcc);
        
        mattAccount.withdrawal(100);
        System.out.println(mattAccount);
        myAcc.deposit(100); 
        System.out.println(myAcc);
        
        System.out.println(mattAccount);
        System.out.println(myAcc);
    }
}