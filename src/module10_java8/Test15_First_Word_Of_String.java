package module10_java8;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Test15_First_Word_Of_String {

    static void main() {

        String str = "Sant vilas keshari";

        Set<Character> result =
                Arrays.stream(str.split(" "))
                        .map(word -> word.charAt(0))
                        .collect(Collectors.toSet());

        System.out.println(result);
    }
}
