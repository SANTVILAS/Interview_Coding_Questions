package module10_java8_Streams;

//  I need to find out second highest occuring charcter

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test05_Second_Highest_Occuring_Character {

    public static void main(String[] args) {

        String str = "Santvilaskesahri";

        Map<Character,Long> map =str.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new,Collectors.counting()));

        System.out.println(map);


        Optional<Map.Entry<Character, Long>> secondHighests=map.entrySet().stream().sorted((I1, I2)->I1.getValue().compareTo(I2.getValue()))
                .skip(1)
                .findFirst();

        map.entrySet().stream().sorted(Map.Entry.comparingByValue()).skip(1);
    //    map.forEach((key,value)-> System.out.println(key+" "+value));

        System.out.println(secondHighests);


    }
}
