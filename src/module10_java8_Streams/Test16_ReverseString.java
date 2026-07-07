package module10_java8_Streams;

public class Test16_ReverseString {

    static void main() {

       String str= "sant";

        String ans = str.chars()
                .mapToObj(c -> (char) c)
                .reduce("",
                        (a, b) -> b + a,
                        (s1, s2) -> s2 + s1);

        System.out.println(str);

    }
}
