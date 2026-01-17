
public class Smallest {

    public static int smallest(int number1, int number2) {

        if (number1 < number2) {
            int answer = number1;
            return answer;
        } else {
            int answer = number2;
            return answer;
        }
    }

    public static void main(String[] args) {
        int answer = smallest(2, 7);
        System.out.println("Smallest: " + answer);
    }
}
