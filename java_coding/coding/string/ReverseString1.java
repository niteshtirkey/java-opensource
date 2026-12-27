package coding.string;

public class ReverseString1 {
    // Reverse a string without using built-in reverse methods
    public static void main(String[] args){
        String str = "Hello java";
        String reversed = "";

        for(int i = str.length() - 1; i>=0; i--){
            reversed += str.charAt(i);
        }

        System.out.println(reversed);
        
    }
}
