import models.Employee;
import models.Person;
import models.Student;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        ArrayList<Person> people = new ArrayList<>();

        people.add(new Employee("John", "Lennon", "Developer", 27045.78));
        people.add(new Employee("George", "Harrison", "Manager", 50000.00));
        people.add(new Student("Ringo", "Starr", 2.10));
        people.add(new Student("Paul", "McCartney", 3.50));

        Collections.sort(people);
        printData(people);
    }

    public static void printData(Iterable<Person> people) {
        for (Person person : people) {
            System.out.printf(Locale.US, "%s earns %.2f tenge%n",
                    person.toString(), person.getPaymentAmount());
        }
    }
}