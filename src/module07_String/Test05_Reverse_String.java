package module07_String;

public class Test05_Reverse_String {


    public static String reverse(String str) {


        char[] ch = str.toCharArray();
        int i = 0;
        int j = ch.length - 1;


        while(i<j){
           char temp = ch[i];
           ch[i] = ch[j];
           ch[j] = temp;
           i++;
           j--;
        }


        String rev = new String(ch);
        return rev;

    }


    static void main() {

        // In how many ways to reverse a String For Ex: String str = "True Story" O/P = "yrotS eurT"

      /*  String str = "True Story";
        String rev = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            rev = rev + str.charAt(i);
        }
        System.out.println(rev);
    }*/


        //second approach

      /*  String str = "True Story";
        String rev = "";
        for (int i = 0; i < str.length(); i++) {
            rev = str.charAt(i) + rev;
        }
        System.out.println(rev);
    }*/

        //using 2 pointer approach


        String str = "True Story";

        String result = reverse(str);

        System.out.println(result);

    }
}