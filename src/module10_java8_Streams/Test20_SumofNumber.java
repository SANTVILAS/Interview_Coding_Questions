package module10_java8_Streams;

import java.util.Arrays;
import java.util.List;

public class Test20_SumofNumber {

    static void main() {

        List<Integer> list=Arrays.asList(1,2,3,4,5,6,7,8,9);
         int sum=list.stream()
                 .mapToInt(Integer::intValue)
                 .sum();

        System.out.println(sum);



    }

}
