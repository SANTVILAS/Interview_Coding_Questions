package module10_java8_Streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test07_Count_Character_Occurence {

 /*   List<String>
     ↓
             "apple"  → a p p l e
"banana" → b a n a n a
"grapes" → g r a p e s
     ↓
    flatMap
     ↓
    ONE Stream<Character>
     ↓
    groupingBy + counting*/

    public static void main(String[] args) {


        List<String> list = Arrays.asList("apple", "banana", "grapes");
        countChracterOccurence(list);


    }

    private static void countChracterOccurence(List<String> list) {

        Map<Character, Long> result=list.stream()
                .flatMap(str->str.chars().mapToObj(c->(char)c))
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        result.forEach((k, v) -> System.out.println(k + " => " + v));

    }

    private static void countCharacterOccurrence(List<String> list) {

        Map<Character, Long> result = list.stream()
                // Convert each string to a stream of characters and flatten
                .flatMap(str -> str.chars().mapToObj(c -> (char) c))
                // Group characters and count their occurrences
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        // Print result
        result.forEach((k, v) -> System.out.println(k + " => " + v));
    }



}
