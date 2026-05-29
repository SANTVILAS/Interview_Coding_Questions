package module10_java8;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Test14_Even_And_Odd_ByoneStream {

    static void main() {

      java.util.Map<Boolean, List<Integer>> result = IntStream.rangeClosed(1,100).boxed().collect(Collectors.partitioningBy(x->x%2==0));


        System.out.println("Even Number ");
        System.out.println(result.get(true));

        System.out.println("Odd Number ");
        System.out.println(result.get(false));
    }
}
