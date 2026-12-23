package coding.string;

import java.util.*;
//Q3. Find duplicate characters in a string
public class duplicate_char {
    public static void main(String[] args){
      String str = "Programming";

      Map<Character, Integer> map = new LinkedHashMap<>();

      for(char ch : str.toCharArray()){
        map.put(ch, map.getOrDefault(ch, 0) + 1);
      }

      map.forEach((ch, count)->{
          if(count > 1){
              System.out.println(ch+ " "+ count);
          };
      });




    }

}

/* Q. How to explain this program in an interview**
     "I use a LinkedHashMap to store characters as keys and their occurrence counts as values. First, I convert the string into a character array and iterate through each character. Using the getOrDefault() method, I retrieve the existing count and increment it by one. Finally, I iterate through the map and print characters whose count is greater than one. The average time complexity is O(n)."
*/
