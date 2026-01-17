
import java.util.ArrayList;
import java.util.Scanner;

public class PersonalInformationCollection {

    public static void main(String[] args) {
        ArrayList<PersonalInformation> infoCollection = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            String firstName = scanner.nextLine();
            if (firstName.isEmpty()) {
                break;
            }
            String lastName = scanner.nextLine();
            String identificationNumber = scanner.nextLine();

            infoCollection.add(new PersonalInformation(firstName, lastName, identificationNumber));
        }
        //do not print the ID number & print 
        for (PersonalInformation info : infoCollection) {
            System.out.println(info.getFirstName() + " " + info.getLastName());
        }
    }
}

//for (int i=0; i < infoCollection.size()); i++) {
//       }System.out.println(infoCollection.getFirstName(i));
//}

