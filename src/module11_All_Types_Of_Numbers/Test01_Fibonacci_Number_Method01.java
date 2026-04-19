package module11_All_Types_Of_Numbers;

public class Test01_Fibonacci_Number_Method01 {
    // 0 1 2 3 5 8 13 21
    public static void main(String[] args) {
        int a = 0;
        int b = 1;

        System.out.print(a+" "+b);

           for(int i=1;i<10;i++){



               int c = a + b;
               System.out.print(" "+c);

               a=b;
               b=c;


           }
    }
}
