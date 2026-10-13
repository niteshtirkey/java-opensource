package string;

public class String7 {
    public static void main(String[] args) {
        // Q. Swapping pair of characters in a String
        // Input - computer
        // Output - [o, c, p, m, t, u, r, e]

        String str = "computer";
        swapPair(str);
    }
    private static void swapPair(String str){
        if(str == null || str.isEmpty()){
            System.out.println("String is null or empty");
            return ;
        }

        char[] ch = str.toCharArray();

        for(int i = 0; i<str.length() -1; i+=2){
            char temp = ch[i];
            ch[i] = ch[i+1];
            ch[i+1] = temp;
        }
        System.out.println(ch);
    }
}
