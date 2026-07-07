package module10_java8_Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;


/*flatMap() is used to flatten nested collections into a single stream. List::stream is a method reference
equivalent to list -> list.stream().
It converts each inner list into a stream and then merges all streams into one continuous stream.*/
/*
List::stream

means:

list -> list.stream()
*/

public class Test11_FlatMap_with_Integer_Value {

    public static void main(String[] args) {

        List<List<Integer>> nestedList = Arrays.asList(
                Arrays.asList(1, 2, 3, 5),
                Arrays.asList(6, 7, 8),
                Arrays.asList(9)
        );

        List<Integer> result = nestedList.stream()

                // Flatten nested list
              //  .flatMap(List::stream)   // Stream<Stream<Integer>>
                .flatMap(list->list.stream())
                // Multiply by 2
                .map(x -> x * 2)

                // Convert to List
                .collect(Collectors.toList());

        System.out.println(result);
    }
}