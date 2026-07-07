package module10_java8_Streams;

import java.util.Arrays;

public class Test13_Flat_Array {

    static void main() {
        int[][] arr = {{1, 2}, {3}, {4, 5, 6}};

        Arrays.stream(arr).flatMapToInt(Arrays::stream).forEach(System.out::println);


    }
}
