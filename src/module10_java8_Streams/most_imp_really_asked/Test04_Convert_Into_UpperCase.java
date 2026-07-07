package module10_java8_Streams.most_imp_really_asked;

import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test04_Convert_Into_UpperCase {

    static void main() {

        List<String> names = List.of("java", "spring", "kafka");

        Function<String,String> uppercase = s->s.toUpperCase();

        names.stream().map(uppercase).forEach(System.out::println);


    }
}
