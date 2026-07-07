package module10_java8_Streams;

import java.util.Arrays;

public class Test11_Flat_array_FlatMapToInt {

    static void main() {
        int[][] arr = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};

        int ans[] = Arrays.stream(arr).flatMapToInt(Arrays::stream).toArray();

        System.out.println(Arrays.toString(ans));
    }
}