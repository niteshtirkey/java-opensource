package coding.string;

import java.util.*;
//Q4. Count the frequency of each character
public class frequency {
//    Q4. Count the frequency of each character
    public static void main(String[] args){
        String str = "Hello";

        Map<Character, Integer> frequency = new LinkedHashMap<>();

        for(char ch: str.toCharArray()){
            frequency.put(ch, frequency.getOrDefault(ch,0)+1);
        }
        System.out.println(frequency);
    }
}
