package module10_java8;

import java.nio.charset.Charset;
import java.util.List;
import java.util.stream.Collectors;

public class Test09_Interview_fav {

    public static void main(String[] args) {

        String str = "$123 I Am A)(9 java $$34#5 Devloper#45";

        //convert charcter into uppercase

        List<Character> upperCase =str.chars()
                .filter(Character::isUpperCase)
                .mapToObj(c->(char)c)
                .collect(Collectors.toList());

        System.out.println(upperCase);

        //get all digit as numeric value

      List<Integer> list=  str.chars()
                .filter(Character::isDigit)
                .map(c->(char)c)
                .mapToObj(Character::getNumericValue)
                .collect(Collectors.toList());

        System.out.println(list);

    }
}
