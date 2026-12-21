package string;

public class String8 {
    public static void main(String[] args){
        // Find a unicode value of character

        String str = "abcxyzABCXYZ";
        System.out.println(str.codePointAt(0));
        System.out.println(str.codePointAt(1));
        System.out.println(str.codePointAt(2));
        System.out.println(str.codePointAt(3));  
        System.out.println(str.codePointAt(4));
    }
}
