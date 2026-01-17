
/**
 *
 * Oh, 280 characters or less can be implemented by:
 * int s = message.size();
 * String
 * ope nevermind, length();
 */
import java.util.ArrayList;

public class MessagingService {

    private ArrayList<Message> messages;

    public MessagingService() {
        this.messages = new ArrayList<>();
    }

    public void add(Message messages) {
        int limit = messages.getContent().length();//this wouldn't return the proper value
        if (limit > 280) {
            return;
        }
        this.messages.add(messages);
    }

    public ArrayList<Message> getMessages() {
        return new ArrayList<>(messages);
    }
}
