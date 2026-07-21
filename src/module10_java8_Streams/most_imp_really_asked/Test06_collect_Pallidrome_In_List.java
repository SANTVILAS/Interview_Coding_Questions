package module10_java8_Streams.most_imp_really_asked;

import java.util.List;
import java.util.stream.Collectors;

public class Test06_collect_Pallidrome_In_List {

    static void main() {

        List<String> list = List.of("madam", "hello", "racecar", "world", "level");

        List<String> palindromes = list.stream()
                .filter(str -> isPalindrome(str))
                .collect(Collectors.toList());

        System.out.println(palindromes);
    }

    private static boolean isPalindrome(String str) {
        String reversed = new StringBuilder(str).reverse().toString();
        return str.equals(reversed);
    }
}
