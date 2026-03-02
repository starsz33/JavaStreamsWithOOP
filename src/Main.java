import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Person> personList = new ArrayList<>();

        System.out.println("enter number of people you want to enter");
        int number = scanner.nextInt();
        for (int i = 1; i <= number; i++) {
            System.out.println("enter your details of person:" + i);
            System.out.println("Name:");
            String name = scanner.next();
            System.out.println("Age:");
            int age = scanner.nextInt();
            System.out.println("City:");
            String city = scanner.next();

            Person person = new Person(name, age, city);
            personList.add(person);
        }
        if(personList.size()>=2){
            System.out.println("enter a new name of the second person");
            String newname=scanner.next();
            personList.get(1).setName(newname);
        }
        Map<Integer,List<String>>groupedByAge=personList.stream().collect((Collectors.groupingBy(Person::getAge,Collectors.mapping(Person::getName,Collectors.toList())

        )));
        System.out.println("\nGrouped By Age:");
        groupedByAge.forEach((age, names) ->
                System.out.println("Age " + age + ": " + names));

        //counting peaple from the same city
        Map<String, Long> groupedByCity =
                personList.stream().collect(Collectors.groupingBy(
                                Person::getCity,
                                Collectors.counting()
                        ));
        System.out.println("\n Grouped By City (Count)");
        groupedByCity.forEach((city,count)->
                System.out.println(city + ": " + count + " people"));

    }

}