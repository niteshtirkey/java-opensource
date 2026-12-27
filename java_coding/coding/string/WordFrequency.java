package coding.string;

import java.util.LinkedHashMap;
import java.util.Map;

public class WordFrequency {
//    Q10. Count occurrences of each word in a string
    public static void main(String[] args) {
        String str = "java is java and spring is java";

        String[] words = str.split(" ");
        Map<String, Integer> map = new LinkedHashMap<>();
        for(String word: words){
            map.put(word, map.getOrDefault(word, 0)+1);
        }
        System.out.println(map);
    }
}
