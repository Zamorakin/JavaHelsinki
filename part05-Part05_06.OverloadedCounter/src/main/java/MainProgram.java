
public class MainProgram {

    public static void main(String[] args) {
        Counter c = new Counter(5);
        c.increase(-2);
        System.out.println(c.value());

        Counter ce = new Counter(2);
        c.decrease();
        System.out.println(c.value());
    }
}
