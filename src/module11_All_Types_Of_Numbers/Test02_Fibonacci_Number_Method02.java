package module11_All_Types_Of_Numbers;

import java.util.stream.IntStream;

public class Test02_Fibonacci_Number_Method02 {

    public static int fib(int n){

        if(n<=1){
            return n;
        }
        return fib(n-1)  + fib(n-2);
    }

    public static void main(String[] args) {
        int n=10;
        IntStream.range(0,n).map(Test02_Fibonacci_Number_Method02::fib).forEach(System.out::print);
    }

}
