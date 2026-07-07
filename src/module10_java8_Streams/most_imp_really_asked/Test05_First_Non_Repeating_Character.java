package module10_java8_Streams.most_imp_really_asked;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test05_First_Non_Repeating_Character {

    static void main() {

        String str = "programming";

        char[] ch=str.toCharArray();
        Map<Character,Integer> map = new LinkedHashMap<>();

        for(Character c:ch){


           /* if(!map.containsKey(c)){
               map.put(c,1);
            }else{
                map.put(c,map.get(c)+1);
            }*/

            map.put(c,map.getOrDefault(c,0)+1);


        }

        System.out.println(map);

        for(Map.Entry<Character,Integer> entry :map.entrySet()){

            if(entry.getValue()==1){
                System.out.println(entry.getKey());
                break;
            }

        }


        System.out.println("========================================");

        Character result = str.chars().mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()))
                .entrySet()
                .stream()
                .filter(e->e.getValue()==1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);

        if (result != null) {
            System.out.println("First Non-Repeating Character: " + result);
        } else {
            System.out.println("No Non-Repeating Character Found");
        }



    }
}
