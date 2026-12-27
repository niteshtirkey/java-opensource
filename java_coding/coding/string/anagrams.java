package coding.string;

import java.util.Arrays;

// Q6. Check whether two strings are anagrams
//Anagrams contain the same characters with the same frequencies.
// Example: `listen` and `silent`.
public class anagrams {
    public static void main(String[] args){
    String s1 = "listen";
    String s2 = "silent";

    char[] a = s1.toCharArray();
    char[] b = s2.toCharArray();

        Arrays.sort(a);
        Arrays.sort(b);
        System.out.println(Arrays.equals(a,b));
    }
}
