package module10_java8;

import org.w3c.dom.ls.LSOutput;

import java.util.*;
import java.util.stream.*;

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

}

