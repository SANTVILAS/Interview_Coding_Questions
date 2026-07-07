package module10_java8_Streams;

import java.util.Arrays;
import java.util.List;

public class Test12_Filter_Element_Start_With_Digit {
//   / Filter this list of string which is starts with digit
    static void main() {

        List<String> listOfStrings = Arrays.asList("One", "2wo", "3hree", "Four", "5ive", "Six");
        listOfStrings.stream().filter(s->Character.isDigit(s.charAt(0))).forEach(System.out::println);
    }
}
