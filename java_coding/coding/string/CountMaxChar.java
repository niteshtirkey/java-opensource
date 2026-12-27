package coding.string;

import java.util.LinkedHashMap;
import java.util.Map;

public class CountMaxChar {
    public static void main(String[] args) {
//        Q11. Find the maximum occurring character in a string

        String str = "banana";
        Map<Character,Integer> map = new LinkedHashMap<>();

        for(char ch : str.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0)+1);
        }

        int maxCount = 0;
        char maxChar = ' ';
        for(Map.Entry<Character,Integer> entry : map.entrySet()){
            if(entry.getValue() > maxCount){
                maxCount = entry.getValue();
                maxChar = entry.getKey();
            }
        }
        System.out.println(maxChar+" : "+maxCount);
    }

}
