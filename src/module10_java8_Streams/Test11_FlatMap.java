package module10_java8_Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Test11_FlatMap {

    static void main() {
        List<List<String>> emails = Arrays.asList(
                Arrays.asList("a@gmail.com", "b@gmail.com"),
                Arrays.asList("c@gmail.com"),
                Arrays.asList("d@gmail.com", "e@gmail.com"));

       java.util.List<String> ans = emails.stream().flatMap(list->list.stream()).collect(Collectors.toList());

       ans.forEach(s-> System.out.println(s));
    }
}
