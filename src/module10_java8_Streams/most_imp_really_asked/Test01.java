package module10_java8_Streams.most_imp_really_asked;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test01 {

    static void main() {

        String str = "$123 I Am A)(9 java $$34#5 Devloper#45";

        //count digit
       // we can use this as well
       // .filter(ch -> Character.isDigit(ch))


     /*   IntStream -> Stream<Character>
                str.chars().mapToObj(ch -> (char) ch)*/





        /*str.chars() returns an IntStream
        Character.isDigit(int ch) accepts an int
        count() works directly on IntStream*/

       long numberOfDigit =str.chars().filter(Character::isDigit).count();
        System.out.println(numberOfDigit);


        //we canb use mapToObje as well

        long numberOfDigit1 = str.chars()
                .mapToObj(ch -> (char) ch)
                .filter(Character::isDigit)
                .count();
      //  when you want to collect in list , Stream<character> then go for mapToObject

      //Use it when you need actual Character objects or want to perform object-stream operations.
        List<Character> digits = str.chars()
                .mapToObj(ch -> (char) ch)
                .filter(Character::isDigit)
                .toList();

        System.out.println("=================================");

        //case-2
       //convert chracter into String
      /*  String.valueOf((char)c)

        means:

        int 49
  ↓
        char '1'
  ↓
        String "1"
        */


        String digits1 = str.chars()
                .filter(Character::isDigit)
                .mapToObj(c -> String.valueOf((char) c))
                .collect(Collectors.joining());

        System.out.println(digits1);


        System.out.println("====================================");

        //Sum Of all Digit

        //Character.getNumericValue('1')  return 1

        int sum = str.chars()
                .filter(ch -> Character.isDigit(ch))
                .map(ch -> Character.getNumericValue(ch))
                .sum();

        System.out.println(sum);


      //Count Alphabets

        System.out.println("==============Count Alphabets======================");

        Long count=str.chars().filter(Character::isLetter)
                .count();

        System.out.println(count);



        //Extract Only Alphabets
        System.out.println("==================Extract Only Alphabets=======================");
        String letters = str.chars()
                .filter(Character::isLetter)
                .mapToObj(c -> String.valueOf((char) c))
                .collect(Collectors.joining());

        System.out.println(letters);


        System.out.println("==================Count Special Characters======================");

        //Count Special Characters
       Long countSpecialChar= str.chars().filter(ch->!Character.isLetterOrDigit(ch)).count();
        System.out.println(countSpecialChar);


        System.out.println("===================Extract Special Characters==========================");

        //Extract Special Characters

       String extractCharcter=str.chars().filter(ch->!Character.isLetterOrDigit(ch) && !Character.isLetterOrDigit(ch) && !Character.isWhitespace(ch))
                .mapToObj(ch -> String.valueOf((char) ch)).collect(Collectors.joining());

        System.out.println(extractCharcter);

        //concept

         str = "Java Spring Boot";

        String[] arr = str.split("\\s+");

        System.out.println(Arrays.toString(arr));

        //[Java, Spring, Boot]


        //Count Words
        System.out.println("================Count Words===========================");
     long countWords=Arrays.stream(str.split("\\s"))
             .count();

        System.out.println(countWords);

        //Find Longest Word

        System.out.println("====================Find Longest Word===================");

        String longest = Arrays.stream(str.split("\\s+"))
                .max(Comparator.comparing(String::length))
                .orElse("");

        System.out.println(longest);

        //Find Duplicate Characters

        System.out.println("===============Find Duplicate Characters=================================");


        str.chars().mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .stream()
                .filter(e->e.getValue()>1)
                .forEach(System.out::println);


        System.out.println("===================Find First Digit===============");

        //find first digit

        System.out.println("=================Find First Digit====================");

        java.util.Optional<Character> firstDigit =str.chars().mapToObj(c->(char)c)
                .filter(Character::isDigit)
                .findFirst();

        System.out.println(firstDigit.orElse(null));


        //Find First Non-Repeated Character

        Character result = str.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        LinkedHashMap::new,
                        Collectors.counting()))
                .entrySet()
                .stream()
                .filter(e -> e.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);

        System.out.println(result);




    }




}
