package module10_java8_Streams;

import java.util.Arrays;
import java.util.List;

/*["apple", "banana", "orange"]

        ↓

Convert each string into chars

[a,p,p,l,e]
        [b,a,n,a,n,a]
        [o,r,a,n,g,e]

        ↓

flatMapToInt()

a,p,p,l,e,b,a,n,a,n,a,o,r,a,n,g,e

        ↓

filter(ch == 'a')

a,a,a,a,a

        ↓

count()

5*/

public class Test11_Count_Number_Character_From_Each_String_Good {

    static void main() {
        List<String> strings = Arrays.asList("apple", "banana", "orange", "grape", "melon");
        char targetChar = 'a'; // Character to count occurrences of

        // Count occurrences of the target character
        long count = strings.stream()
                .flatMapToInt(String::chars) // Convert each string to an IntStream of characters
                .filter(ch -> ch == targetChar) // Filter for the target character
                .count(); // Count the matching characters

        System.out.println("Number of occurrences of '" + targetChar + "': " + count);


    }
}
