package module07_String;

import java.util.Arrays;

public class Test06_Anagram {
   public static boolean anagram(String s, String t){


       //char array me convert kro dono string ko
          char[] ch=s.toCharArray();
          char[] dh=t.toCharArray();
//ab sort kro string ko
         Arrays.sort(ch);
         Arrays.sort(dh);

         //loop se compare kro dono string ke char array ko

       for(int i=0;i<ch.length;i++){
           if(ch[i]!=dh[i]){
               return false;

           }
       }
return true;

   }

    static void main() {

        String s = "anagram";
        String t = "nagaram";
        System.out.println(anagram(s, t));
    }

}
