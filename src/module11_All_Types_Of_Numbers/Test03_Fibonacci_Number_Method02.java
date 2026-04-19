package module11_All_Types_Of_Numbers;

import java.util.stream.Stream;

public class Test03_Fibonacci_Number_Method02 {

    public static void main(String[] args) {
        int n =10;
        Stream.iterate(new int[]{0, 1}, f -> new int[]{f[1], f[0] + f[1]})
                .limit(n)
                .map(f -> f[0]) // Extract the first number from each pair
                .forEach(System.out::println);

    }
}
