package module10_java8_Streams;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Test06_Remove_Duplicate_word_From_Strting {

    //write a java program to remove duplicate word from string


    public static void main(String[] args) {

        String str = "India is great and India is big and India is pwerful";

        String[] arr = str.split(" ");

        Set<String> set = new HashSet<>();

       List<String> list = Arrays.stream(arr).filter(x->!set.add(x)).collect(Collectors.toList());

        List<String> list1=Arrays.stream(arr).distinct().collect(Collectors.toList());

        System.out.println(list);


        System.out.println(list1);
    }
}
