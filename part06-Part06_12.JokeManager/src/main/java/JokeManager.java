
import java.util.ArrayList;
import java.util.Random;

public class JokeManager {

    private ArrayList<String> list = new ArrayList<>();

    public JokeManager() {
        this.list = new ArrayList<>();
    }

    public void addJoke(String joke) {
        this.list.add(joke);
        if (list.isEmpty()) {
            System.out.println("Jokes are in short supply.");
        }
    }

    public String drawJoke() {
        if (list.size() == 0) {
            return "Jokes are in short supply.";
        }
        Random random = new Random();
        int randomIndex = random.nextInt(list.size());

        String randJoke = list.get(randomIndex);
        return randJoke;
    }

    public void printJokes() {
        System.out.println("Drawing a joke.");
        if (list.isEmpty()) {
            System.out.println("Jokes are in short supply.");
        }

        for (String jokes : list) {
            System.out.println(jokes);
        }
    }
}
