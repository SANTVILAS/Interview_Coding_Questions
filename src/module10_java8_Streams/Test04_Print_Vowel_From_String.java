package module10_java8_Streams;

public class Test04_Print_Vowel_From_String {

    public static void main(String[] args) {

        String str = "Santvilas";

            int ans = str.indexOf('P');
        System.out.println(ans);

        Long count=str.chars().filter(c->"aeiou".indexOf(c)<0).count();

        System.out.println(count);

        System.out.println("++++++++++++++++++++++++++++++++++++++++");

       str.chars().mapToObj(c->(char)c).filter(c->"aeiou".indexOf(c)>=0).forEach(System.out::println);




    }
}
