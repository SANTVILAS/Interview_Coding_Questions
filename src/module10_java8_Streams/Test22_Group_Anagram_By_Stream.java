package module10_java8_Streams;


import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/*Given List<String>, Find anagrams (An anagram is
        a word or phrase formed by rearranging the letters of another word or phrase, using all the original letters exactly once)*/
public class Test22_Group_Anagram_By_Stream {

/*
    Step 1: Ask yourself

    How can I identify that two words are anagrams?

    Example:

    listen
            silent
    enlist

    If I sort their characters:

    listen -> eilnst
    silent -> eilnst
    enlist -> eilnst

    All produce the same result.

💡 Key Insight: Sorted characters can be used as a unique key for an anagram group.

            Step 2: What data structure should I use?

    You need:

    key     -> list of words
    eilnst  -> [listen, silent, enlist]
    art     -> [rat, tar]
    dgo     -> [god, dog]

    So naturally:

    Map<String, List<String>>
    Step 3: How to build this map using Streams?*/

/*    Whenever you hear:

            "Group something based on a key"

    Think:

            Collectors.groupingBy(...)

    Pattern:

            stream.collect(groupingBy(item -> key))

    For this question:

    groupingBy(word -> sortedWord)
    Step 4: How to create the key?

    For every word:

    char[] arr = word.toCharArray();
Arrays.sort(arr);
    String key = new String(arr);

    That's the only logic you need to remember.*/

    static void main() {

        List<String> words = Arrays.asList("listen", "silent", "enlist", "rat", "tar", "god", "dog", "evil", "vile", "veil");

        // i want to go each stringf and sort,

        //I need to store it in map
        Map<String,List<String>> map= words.stream()
                .collect(Collectors.groupingBy(word->{

                    char[] charArray =word.toCharArray();
                            Arrays.sort(charArray);
                                    return new String(charArray);
                }));


        map.values().stream()
                        .filter(group->group.size()>1)
                                .forEach(System.out::println);
    }
}
