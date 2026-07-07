package module10_java8_Streams.java21_Streams;


import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

record Employee(int id, String name, double salary) {

}


public class Test {

    static void main() {

        List<Employee> employees = new ArrayList<>(List.of(
                new Employee(103, "Rahul", 65000),
                new Employee(101, "Santvilas", 90000),
                new Employee(104, "Amit", 50000),
                new Employee(102, "Priya", 75000)
        ));

        System.out.println("Original List");
        employees.forEach(System.out::println);


        //sort by id


        System.out.println("===================");
        employees.sort(Comparator.comparing(Employee::id));

        employees.forEach(System.out::println);

        System.out.println("===================");


        //sort by name

        employees.sort(Comparator.comparing(Employee::name));

        employees.forEach(System.out::println);

        //Sort by salary decending

        System.out.println("==================================");

        employees.sort(Comparator.comparing(Employee::salary).reversed());

        employees.forEach(System.out::println);


        System.out.println("==================================");

        //Sort by Name, then ID


        employees.sort(Comparator.comparing(Employee::salary).thenComparing(Employee::id));

        employees.forEach(System.out::println);

    }

}
