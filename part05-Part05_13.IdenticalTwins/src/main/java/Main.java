
public class Main {

    public static void main(String[] args) {
        SimpleDate date1 = new SimpleDate(10, 5, 1990);
        SimpleDate date2 = new SimpleDate(10, 5, 1990);

        Person person1 = new Person("Alice", date1, 170, 65);
        Person person2 = new Person("Alice", date2, 170, 65);

        System.out.println(person1.equals(person2)); // Should print debug information
        
        SimpleDate date = new SimpleDate(24, 3, 2017);
        SimpleDate date3 = new SimpleDate(23, 7, 2017);

        Person leo = new Person("Leo", date, 62, 9);
        Person lily = new Person("Lily", date2, 65, 8);

        if (leo.equals(lily)) {
            System.out.println("Is this quite correct?");
        }

        Person leoWithDifferentWeight = new Person("Leo", date, 62, 10);

        if (leo.equals(leoWithDifferentWeight)) {
            System.out.println("Is this quite correct?");
        }
        if (!leo.equals(leoWithDifferentWeight)) {
            System.out.println("Shoot McGoots.");
        }
    }
} 
 