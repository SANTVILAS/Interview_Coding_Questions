package module10_java8_Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test17_Merge_Two_List {

   /* Step 1 — Understand the Problem

    There are 2 tasks:

    Combine both lists
    Sort the combined data

    Always break Stream problems into operations.*/

    static void main() {
        List<Integer> list1 = Arrays.asList(1, 3, 5, 7, 9);
        List<Integer> list2 = Arrays.asList(2, 4, 6, 8, 10);


        java.util.List<Integer> mergeList =Stream.concat(list1.stream(),list2.stream()).sorted().collect(Collectors.toList());
        System.out.println(mergeList);

    }
}
