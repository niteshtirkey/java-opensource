package array;

// Q. Swap two numbers without temporary variable

public class Array2 {
    public static void main(String[] args){
        int a = 10;
        int b = 20;

        a = a + b;
        b = a - b;
        a = a - b;

        System.out.println(a);
        System.out.println(b);

    }
}
