package module07_String;

public class Test01_String_Compression_practice {

    static void main() {
        String str = "aaaabbccccd";
        String ans ="";

        char[] arr = str.toCharArray();

        //take 2 pointer approach
        int i=0;
        int j=0;

        while(j<arr.length){
         if(arr[i]==arr[j]){
             j++;
         }else{
             //we need to append number in resultant string
             int len = j-i;
             ans =ans +arr[i];
             if(len>1){
                 ans = ans + len;
             }
             i=j;
         }

        }
        ans = ans + arr[i];
        int len = j - i;
        if (len > 1) {
            ans = ans + len;
        }
        System.out.println(ans);
    }
}
