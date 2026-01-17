
/**
 *
 * @author 13198
 */
public class Whistle {

    private String sound;

    public Whistle(String whistleSound) {
        this.sound = whistleSound; // Initialize the sound
    }
    public void sound() {
        System.out.println(this.sound); // Print the sound
    }

    public static void main(String[] args) {
        Whistle duckWhistle = new Whistle("Quack");
        Whistle roosterWhistle = new Whistle("Peet");

        // Call their sound method
        duckWhistle.sound();
        roosterWhistle.sound();
        duckWhistle.sound();
        
        System.out.println(duckWhistle);
     
    }
}