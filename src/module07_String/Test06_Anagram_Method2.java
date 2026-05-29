package module07_String;

public class Test06_Anagram_Method2 {

    public static boolean anagram(String s, String t){

        int arr[] = new int[256];



        for(int i=0;i<s.length();i++){
            arr[s.charAt(i)]++;
        }
        for(int i=0;i<t.length();i++){
            arr[t.charAt(i)]--;
        }

        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0){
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
