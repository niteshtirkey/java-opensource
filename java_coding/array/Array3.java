package array;

// Q. Find largest of three numbers

public class Array3 {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        int c = 15;
        int d = 22;

        int largestNumber = a > (b > c ? b : c) ? a : (b > c ? b : c);
        int largest = Math.max(Math.max(a,b), Math.max(c,d));
        System.out.print(largest);
    }
}
