package module07_String;

import java.util.HashMap;
import java.util.Map;

public class Test04_Longest_SubsString_withiout_Repeating_Charcter {

    public int longestSubstring(String s){

        int n = s.length();
        if(n<1){
            return n;
        }
        int maxLen = 0;
        int i=0;
        int j=0;
        Map<Character,Integer> map = new HashMap<>();

        while(j<s.length()){
            char ch = s.charAt(j);
            if(map.containsKey(ch) && map.get(ch)>=i){
                int len = j-1;
                maxLen = Math.max(maxLen,len);

             //i ko lekar jao o ko purani position se ek 1 aage
                while(s.charAt(i)!=ch){
                    i++;
                }
                i++;
            }
            map.put(ch,j);
            j++;

        }
        return maxLen;
    }


    public static void main(String[] args) {


    }
}
