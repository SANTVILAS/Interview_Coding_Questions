package module10_java8_Streams;

import java.util.Arrays;
import java.util.List;

public class Test03_Number_IS_Equal_ToSome_Of_Other_Number {

    public static void main(String[] args) {

       List<Integer> numbers = Arrays.asList(1,2,3,6);

       for(Integer num:numbers){

           int sumOFNumber = numbers.stream().filter(n->n != num).mapToInt(Integer::intValue).sum();

           if(num == sumOFNumber){

               System.out.println(num);
           }

       }

    }
}
