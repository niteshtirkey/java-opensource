package string;

public class String4 {
    public static void main(String[] args) {
        // Q. Replace a character at a specific index in a String
        // using StringBuilder
        // Input - javaDrogramming
        // Output - javaProgramming

        String str = "javaDrogramming";
        int index = 4;
        char ch = 'P';

        StringBuilder str1 = new StringBuilder(str);
        str1.setCharAt(index, ch);
        System.out.println(str1);

    }
}
