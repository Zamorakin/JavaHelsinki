
import java.util.Objects;

public class Person {

    private String name;
    private SimpleDate birthday;
    private int height;
    private int weight;

    public Person(String name, SimpleDate birthday, int height, int weight) {
        this.name = name;
        this.birthday = birthday;
        this.height = height;
        this.weight = weight;
    }

    @Override
    public boolean equals(Object compared) {
        if (this == compared) {
            return true;
        }
        if (!(compared instanceof Person)) {
            return false;
        }
        System.out.println("Method is being called.");

        Person compar = (Person) compared;

        System.out.println("Comparing:");
        System.out.println("this.name = " + this.name + " | compar.name = " + compar.name);
        System.out.println("this.height = " + this.height + " | compar.height = " + compar.height);
        System.out.println("this.weight = " + this.weight + " | compar.weight = " + compar.weight);
        System.out.println("this.birthday = " + this.birthday + " | compar.birthday = " + compar.birthday);
        
        if (this.name.equals(compar.name)
                && this.height == compar.height
                && this.weight == compar.weight
                && Objects.equals(this.birthday, compar.birthday)) {
            
            return true;
        }
        return false;
    }
}
