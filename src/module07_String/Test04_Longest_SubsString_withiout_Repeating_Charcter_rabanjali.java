package module07_String;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Test04_Longest_SubsString_withiout_Repeating_Charcter_rabanjali {


    private static int lengthOfLongestSubsString_brute_force(String str) {

        int maxLen = 0;
        int n = str.length();

        //outer for loop for iterating

        for (int i = 0; i < str.length(); i++) {
            Set<Character> set = new HashSet<>();
            for (int j = i; j < str.length(); j++) {
                char ch = str.charAt(j);
                if (set.contains(ch)) {
                    break;
                }
                set.add(ch);
                maxLen = Math.max(maxLen, j - i + 1);
            }
        }
        return maxLen;
    }

    public static int lengthOfLongestSubsString_brute_improvement(String str) {
        //using HashMap


        //right will expand and left will shrink

        //we will maintain frequency here and ones we get duplicate character, so here expansion phase done
        // shrinking phase start by reducing frequency from map util it become 0
        //delete entry for repeated character and move left pointer ahead

        //we need to move left ubntil a get removed fir that we nbeed to apply while loop

        //deabcabcbb, here we can see, shrinking phase inside while loop


        int left = 0, maxLen = 0;

        Map<Character, Integer> map = new HashMap();


        for (int right = 0; right < str.length(); right++) {

            char ch = str.charAt(right);
            map.put(ch, map.getOrDefault(ch, 0) + 1);


            while (map.get(ch) > 1) {
                char leftChar = str.charAt(left);
                map.put(leftChar, map.get(leftChar) - 1);
                left++;
            }

            maxLen = Math.max(maxLen, right - left + 1);

        }
        return maxLen;

    }


    static void main() {

        String str = "abcabcbb";
        //    int ans=lengthOfLongestSubsString_brute_force(str);
        int ans = lengthOfLongestSubsString_brute_improvement(str);

        System.out.println(ans);

    }
}
