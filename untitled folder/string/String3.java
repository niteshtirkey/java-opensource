package string;

public class String3 {
    public static void main(String[] args) {
        // Q. Replace a character at a specific index in a String
        // Input - javaDrogramming
        // Output - javaProgramming

        String str = "javaDrogramming";
        int index = 4;
        char ch = 'P';

        str = str.substring(0,index)+ch+str.substring(index+1);
        System.out.println(str);
    }
}
