package coding.string;

public class ReverseOrderWord {
//    Reverse the order of words in a string
    public static void main(String[] args){
        String str = "i love java";

        String[] words = str.split(" ");
        StringBuilder result = new StringBuilder();

        for(int i = words.length -1; i >=0; i--){
            result.append(words[i]);
            if(i != 0) {
                result.append(" ");
            }
        }
        System.out.println(result);
    }


}

