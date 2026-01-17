
public class Greatest {

    public static int greatest(int number1, int number2, int number3) {
        int max = Math.max(number1, Math.max(number2, number3));
        int greatest = max;
        return greatest;
    }

    public static void main(String[] args) {
        int answer = greatest(2, 7, 3);
        System.out.println("Greatest: " + answer);
    }
}
