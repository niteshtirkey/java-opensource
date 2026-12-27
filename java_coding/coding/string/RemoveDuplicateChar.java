package coding.string;
import java.util.*;

public class RemoveDuplicateChar {

//    Q7. Remove duplicate characters from a string
    public static void main(String[] args){
        String str = "programming";

        Set<Character> set = new LinkedHashSet<>();
        StringBuilder result = new StringBuilder();

        for(char ch : str.toCharArray()){
            if(!set.contains(ch)){
                set.add(ch);
                result.append(ch);
            }
        }
        System.out.println(result);
    }
}
