package module10_java8_Streams;

public class Test02_ReverseString_Using_Java8 {

    public static void main(String[] args) {
        String str  =  "Santvilas";

        String revString=str.chars().mapToObj(c->String.valueOf((char)c)).reduce((s1,s2)->s1+s2).orElse("");
        System.out.println(revString);
    }
}
