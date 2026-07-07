package module10_java8_Streams;

import java.util.Arrays;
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
