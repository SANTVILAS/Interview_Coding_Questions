package module07_String;

public class Test01_String_Compression {

    public static void main(String[] args) {
          String str = "aaaabbbcccc";
          char [] arr= str.toCharArray();
          String ans  = "";

           int i=0;
           int j=0;

           while(j<arr.length){

               if(str.charAt(i)==str.charAt(j)){
                 j++;

               }else{
                   ans = ans + arr[i];
                   int len = j-i;
                   if(len>1){
                       ans  = ans +len;
                   }
                   i = j;
               }
           }

        System.out.println(ans);

           }




}
