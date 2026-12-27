package coding.string;

public class ReverseEachWord {
//    Q8. Reverse each word in a string
    public static void main(String[] args){
        String str = "hello world";

        String[] words = str.split(" ");
        StringBuilder result = new StringBuilder();

        for(String word: words){
            for(int i = word.length() -1; i>=0; i--){
                result.append(word.charAt(i));
            }
            result.append(" ");
        }
        System.out.println(result);
    }
}
