package module10_java8_Streams;

import java.util.*;
import java.util.stream.*;


/*
Employee {Long id, String name, String deptName, String projectNames} //projectNames = "A,B,C"

10,"ABC","Dept1","A,B"

        11,"DEF","Dept2","B"

        12,"GHI","Dept1","C,X"

        13,"JKL","Dept1","A"

        14,"MNO","Dept2","C"

public List<String> getProjectNames(List<Employee> empList, String deptName) {

    //write the logic to get list of the unique project names for the given department

}

String value = "A,B,C,D"
*/


class Employee {

    Long id;
    String name;
    String deptName;
    String projectNames;

    public Employee(Long id, String name,
                    String deptName,
                    String projectNames) {

        this.id = id;
        this.name = name;
        this.deptName = deptName;
        this.projectNames = projectNames;
    }

    public String getDeptName() {
        return deptName;
    }

    public String getProjectNames() {
        return projectNames;
    }
}

public class Test18_Walamart_Akhil_FlatMap {



    public static List<String> getProjectNames(
            List<Employee> empList,
            String deptName) {

        return empList.stream()
                // 1. Get employees from the required department
                .filter(emp -> emp.getDeptName().equals(deptName))

                // 2. "A,B" → ["A", "B"]
                //    "C,X" → ["C", "X"]
                //    Then flatten everything into one Stream<String>
                .flatMap(emp ->
                        Arrays.stream(emp.getProjectNames().split(","))
                )

                // 3. Remove duplicate project names
                .distinct()

                // 4. Convert Stream<String> → List<String>
                .collect(Collectors.toList());
    }

    static void main() {

        List<Employee> list = Arrays.asList(

                new Employee(10L, "ABC",
                        "Dept1", "A,B"),

                new Employee(11L, "DEF",
                        "Dept2", "B"),

                new Employee(12L, "GHI",
                        "Dept1", "C,X"),

                new Employee(13L, "JKL",
                        "Dept1", "A"),

                new Employee(14L, "MNO",
                        "Dept2", "C")
        );

        List<String> result =
                getProjectNames(list, "Dept1");
        System.out.println(result);
    }

    /*
    public static List<String> getProjectNames(
            List<Employee> empList,
            String deptName) {

        return empList.stream()

                // Filter department
                .filter(emp ->
                        emp.getDeptName()
                                .equals(deptName))

                // Convert "A,B" -> Stream<String>
                .flatMap(emp ->
                        Arrays.stream(
                                emp.getProjectNames()
                                        .split(",")))

                // Remove duplicates
                .distinct()

                // Convert to List
                .collect(Collectors.toList());
    }
*/

}

