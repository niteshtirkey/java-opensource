package string;

import java.util.Arrays;

public class String6 {
    public static void main(String[] args) {
        // Q. To sort a String - [Accending order]
        // Input - hello
        // Output - ehllo

        String str = "hello";
        char[] charArr = str.toCharArray();
        Arrays.sort(charArr);
        String sortedString = new String(charArr);
        System.out.println(sortedString);

    }
}
