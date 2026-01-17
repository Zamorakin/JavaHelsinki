
import java.util.ArrayList;

public class Menu {

    private ArrayList<String> meals;

    public Menu() {
        this.meals = new ArrayList<>();
    }

    public void addMeal(String meal) {
        if (!meals.contains(meal)) { //This works, while (meals.contains(meal) does not. The opposite adds it if it is already present on the list. 
            meals.add(meal);
        }
    }

    public void printMeals() {
        for (String prnt : this.meals) {
            System.out.println(prnt);
        }
    }

    public void clearMenu() {
        meals.clear();
    }
}
