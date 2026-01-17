
import java.util.ArrayList;

public class Room {

    ArrayList<Person> hList = new ArrayList<>();

    public Room() {

    }

    public void add(Person person) {
        this.hList.add(person);
    }

    public boolean isEmpty() {
        if (hList.isEmpty()) {
            return true;
        }
        return false;
    }

    public ArrayList<Person> getPersons() {
        return this.hList;
    }

    public Person shortest() {
        if (hList.isEmpty()) {
            return null;
        }
        
        Person retObj = this.hList.get(0);
        
        for (Person shList : hList) {
            int comp = shList.getHeight();

            if (retObj.getHeight() > comp) {
                retObj = shList;
            }
        }
        return retObj;
    }

    public Person take() {
        if (hList.isEmpty()) {
            return null;
        }
        Person sh = shortest();//initializes shortest to find shortest person
        if (sh != null && hList.contains(sh)) {
            hList.remove(sh);
        }
        return sh;
    }

}
