package string;

public class String5 {
    public static void main(String[] args) {
        // Q. Reverse a String
        // Input - ashutosh
        // Output - hsotuhsa

        String str = "Java";
        String revString = "";
        for(int i=0; i<str.length();i++){
            revString = str.charAt(i)+revString;
        }
        System.out.println(revString);
    }
}
