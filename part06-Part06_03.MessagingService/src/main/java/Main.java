
public class Main {

    public static void main(String[] args) {
        MessagingService service = new MessagingService();

        service.add(new Message("Alice", "Hello!"));
        service.add(new Message("Bob", "Hi there!"));

        System.out.println(service.getMessages()); // Will print messages using Message.toString()

    }
}
