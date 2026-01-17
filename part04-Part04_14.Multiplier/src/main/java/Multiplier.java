public class Multiplier {
    private int number; 
    
    // multiplier number, i.e. 2 or 3 or 4. 
    public Multiplier(int number){
        this.number = number; 
    }  
    public int multiply (int number) {
        return this.number * number; //this.number pulls the number from multiply. 
        //number is still set to multiplier's number
    }
}
