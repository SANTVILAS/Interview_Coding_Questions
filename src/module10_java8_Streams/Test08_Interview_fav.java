package module10_java8_Streams;

import java.util.List;
import java.util.stream.Collectors;

public class Test08_Interview_fav {

    public static void main(String[] args) {

        //sum of Digits


        String str = "$123 I Am A)(9 java $$34#5 Devloper#45";

        int ans=str.chars().filter(x->Character.isDigit(x)).map(x->Character.getNumericValue(x)).sum();

        System.out.println(ans);

        System.out.println("=============================================");


        //print all digits
        str.chars().filter(Character::isDigit)
                .mapToObj(c->(char)c)
                .forEach(System.out::println);

        System.out.println("=============================================");

        //Filter out all character

       List<Character> list = str.chars().filter(Character::isAlphabetic).mapToObj(c->(char)c).collect(Collectors.toList());

        System.out.println(list);

        //count Digit

        long ans1=str.chars().filter(Character::isDigit).count();
        System.out.println(ans1);

        System.out.println("=============================================");

        //count letter
        long ans2=str.chars().filter(Character::isAlphabetic).count();
        System.out.println(ans2);

        //Count white Space

        long ans3=str.chars().filter(Character::isWhitespace).count();
        System.out.println(ans3);


    }
}
