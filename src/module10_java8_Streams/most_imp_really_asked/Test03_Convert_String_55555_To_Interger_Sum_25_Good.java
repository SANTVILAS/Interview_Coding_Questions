package module10_java8_Streams.most_imp_really_asked;

import java.util.Arrays;

public class Test03_Convert_String_55555_To_Interger_Sum_25_Good {


    public static int convertString_Integer(String str){

            int num=Integer.parseInt(str);

            int sum =0;
            while(num>0){

                sum =sum + num%10;
                num = num/10;

            }

            return sum;
    }


/*
    "55555"

            ↓

    chars()

↓

        53 53 53 53 53

        ↓

    map(ch -> ch-'0')

            ↓

            5 5 5 5 5

            ↓

    sum()

↓

        25*/

    public static int convertString_Integer_Using_java8(String str){
          return str.chars().map(ch->ch-'0').sum();
    }


    public static int convertString_Integer_Using_Predefine_readable(String str){
      return str.chars().map(Character::getNumericValue).sum();
    }


    //By Split method and parse int

    public static int sumOfDigits(String str) {

        return Arrays.stream(str.split(""))
                .mapToInt(Integer::parseInt)
                .sum();
    }


    //By MapToObject

    public static int sumOfDigits1(String str) {

        return str.chars()
                .mapToObj(ch -> Character.getNumericValue(ch))
                .reduce(0, Integer::sum);
    }



    static void main() {


        String str ="55555";
        int sumAns = convertString_Integer(str);
            System.out.println(sumAns);

        System.out.println("============================");

        int ans=convertString_Integer_Using_java8(str);

        System.out.println(ans);

    }

}
